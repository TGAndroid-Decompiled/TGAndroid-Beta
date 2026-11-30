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
public final class isb extends FrameLayout implements qrb {
    public final m2a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public isb(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(hl.M(16.0f));
        m2a m2aVar = new m2a(context);
        this.a = m2aVar;
        m2aVar.setReportChanges(true);
        m2aVar.setSeparatorsCount(18);
        m2aVar.setDelegate(new d39(this, (byte) 16));
        m2aVar.setImportantForAccessibility(2);
        addView(m2aVar, rwe.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = xrb.w0(null, xrb.I6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(qia.U0), getMeasuredWidth() - hl.M(39.0f), hl.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(qia.U0 / this.b);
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
        m2a m2aVar = this.a;
        if (m2aVar == null) {
            return;
        }
        try {
            int w0 = xrb.w0(null, xrb.Mj, false);
            if (w0 != this.d) {
                this.d = w0;
                m2aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
