package defpackage;

import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.Locale;
public final class gu4 extends FrameLayout {
    public dha a;
    public float b;
    public float c;
    public float d;
    public tp e;
    public String f;
    public TextPaint h;
    public int n;

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        TextPaint textPaint = this.h;
        textPaint.setColor(l8c.v0(null, l8c.A6, false));
        canvas.drawText(this.f, cn.M(24.0f), cn.M(24.0f), textPaint);
        textPaint.setColor(l8c.v0(null, l8c.C6, false));
        String format = String.format(Locale.ROOT, "%.2f", Float.valueOf(this.d));
        canvas.drawText(format, (getMeasuredWidth() - cn.M(8.0f)) - textPaint.measureText(format), this.a.getY() + cn.M(23.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.n != size) {
            dha dhaVar = this.a;
            float floatValue = ((Float) this.e.get(null)).floatValue();
            float f = this.b;
            dhaVar.setProgress((floatValue - f) / (this.c - f));
            this.n = size;
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.a.getSeekBarAccessibilityDelegate().g(this, i, bundle)) {
            return false;
        }
        return true;
    }
}
