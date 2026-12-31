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
public final class kve extends FrameLayout implements tue {
    public final v2a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public kve(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(pm.M(16.0f));
        v2a v2aVar = new v2a(context);
        this.a = v2aVar;
        v2aVar.setReportChanges(true);
        v2aVar.setSeparatorsCount(18);
        v2aVar.setDelegate(new m59(this, (byte) 19));
        v2aVar.setImportantForAccessibility(2);
        addView(v2aVar, g2i.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Ej));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = ave.v0(null, ave.C6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(oia.U0), getMeasuredWidth() - pm.M(39.0f), pm.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(oia.U0 / this.b);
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
        v2a v2aVar = this.a;
        if (v2aVar == null) {
            return;
        }
        try {
            int v0 = ave.v0(null, ave.Ej, false);
            if (v0 != this.d) {
                this.d = v0;
                v2aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
