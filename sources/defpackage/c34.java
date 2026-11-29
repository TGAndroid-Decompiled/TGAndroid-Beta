package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
public final class c34 extends ImageView {
    public int a;
    public wm b;
    public boolean c;
    public hn d;
    public h24 e;
    public final gp5[] f;
    public float h;
    public ValueAnimator n;

    public c34(Context context) {
        super(context);
        this.f = new gp5[2];
        setScaleType(ImageView.ScaleType.CENTER);
        int i = brb.i6;
        hg0 Y = brb.Y(brb.w0(null, i, false), hm.L(2.0f), hm.L(2.0f));
        wrb M = asb.M(i);
        setBackground(Y);
        asb.j(this, Y, null, M, null);
    }

    public final void a(qw3 qw3Var, boolean z) {
        setImageDrawable(qw3Var);
        this.c = z;
    }

    public hn getSpan() {
        return this.d;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (isPressed()) {
            float f = this.h;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / hm.r) / 100.0f) + f;
                this.h = min;
                this.h = Utilities.i(min, 1.0f, 0.0f);
                invalidate();
            }
        }
        float f2 = ((1.0f - this.h) * 0.2f) + 0.8f;
        canvas.save();
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.view.View");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.n) != null) {
                valueAnimator.removeAllListeners();
                this.n.cancel();
            }
            if (!z) {
                float f = this.h;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.n = ofFloat;
                    ofFloat.addUpdateListener(new ft1(this, (byte) 25));
                    this.n.addListener(new wh2(this, (byte) 20));
                    b10.o(5.0f, this.n);
                    this.n.setDuration(350L);
                    this.n.start();
                }
            }
        }
    }

    public void setSpan(hn hnVar) {
        this.d = hnVar;
    }
}
