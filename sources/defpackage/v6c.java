package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.ThemeActivity;
public final class v6c extends FrameLayout implements c6c {
    public final nfa a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public v6c(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(cm.M(16.0f));
        nfa nfaVar = new nfa(context);
        this.a = nfaVar;
        nfaVar.setReportChanges(true);
        nfaVar.setSeparatorsCount(18);
        nfaVar.setDelegate(new pf9(this, (byte) 16));
        nfaVar.setImportantForAccessibility(2);
        addView(nfaVar, zdf.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Ej));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = j6c.v0(null, j6c.C6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(hwa.U0), getMeasuredWidth() - cm.M(39.0f), cm.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(hwa.U0 / this.b);
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.a.getSeekBarAccessibilityDelegate().g(this, i, bundle)) {
            return false;
        }
        return true;
    }

    @Override
    public final void updateColors() {
        nfa nfaVar = this.a;
        if (nfaVar == null) {
            return;
        }
        try {
            int v0 = j6c.v0(null, j6c.Ej, false);
            if (v0 != this.d) {
                this.d = v0;
                nfaVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
