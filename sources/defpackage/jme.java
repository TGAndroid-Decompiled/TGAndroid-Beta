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
public final class jme extends FrameLayout implements rle {
    public final w8a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public jme(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(nm.M(16.0f));
        w8a w8aVar = new w8a(context);
        this.a = w8aVar;
        w8aVar.setReportChanges(true);
        w8aVar.setSeparatorsCount(18);
        w8aVar.setDelegate(new h39(this, (byte) 19));
        w8aVar.setImportantForAccessibility(2);
        addView(w8aVar, euh.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Ej));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = yle.v0(null, yle.C6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(apa.U0), getMeasuredWidth() - nm.M(39.0f), nm.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(apa.U0 / this.b);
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
        w8a w8aVar = this.a;
        if (w8aVar == null) {
            return;
        }
        try {
            int v0 = yle.v0(null, yle.Ej, false);
            if (v0 != this.d) {
                this.d = v0;
                w8aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
