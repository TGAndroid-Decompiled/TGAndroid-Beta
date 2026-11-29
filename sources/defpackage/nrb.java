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
public final class nrb extends FrameLayout implements tqb {
    public final n1a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public nrb(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(hm.L(16.0f));
        n1a n1aVar = new n1a(context);
        this.a = n1aVar;
        n1aVar.setReportChanges(true);
        n1aVar.setSeparatorsCount(18);
        n1aVar.setDelegate(new e29(this, (byte) 16));
        n1aVar.setImportantForAccessibility(2);
        addView(n1aVar, dve.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = brb.w0(null, brb.I6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(rha.U0), getMeasuredWidth() - hm.L(39.0f), hm.L(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(rha.U0 / this.b);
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
        n1a n1aVar = this.a;
        if (n1aVar == null) {
            return;
        }
        try {
            int w0 = brb.w0(null, brb.Mj, false);
            if (w0 != this.d) {
                this.d = w0;
                n1aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
