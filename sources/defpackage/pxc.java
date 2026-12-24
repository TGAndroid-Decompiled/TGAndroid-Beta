package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class pxc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final rxc e;

    public pxc(rxc rxcVar, Context context) {
        super(context);
        this.e = rxcVar;
        this.c = false;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        canvas.save();
        rxc rxcVar = this.e;
        Drawable drawable = rxcVar.p1;
        RectF rectF = rxcVar.v1;
        int M = cn.M(6.0f) + (rxcVar.w1 - rxcVar.u0);
        int M2 = (rxcVar.w1 - rxcVar.u0) - cn.M(13.0f);
        int M3 = cn.M(50.0f) + getMeasuredHeight();
        int i4 = rxcVar.u0;
        int i5 = cn.m;
        int i6 = M2 + i5;
        int i7 = M + i5;
        int i8 = (M3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = cn.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - rxcVar.u0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / cn.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + rxcVar.u0 + i6;
        float f2 = cn.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - rxcVar.u0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!rxcVar.L1) {
            if (f != 1.0f) {
                l8c.q0.setColor(rxcVar.y1);
                rectF.set(rxcVar.v0, rxcVar.u0 + i6, getMeasuredWidth() - rxcVar.v0, cn.M(24.0f) + rxcVar.u0 + i6);
                canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, l8c.q0);
            }
            int M4 = cn.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i7, (getMeasuredWidth() + M4) / 2, cn.M(4.0f) + i7);
            l8c.q0.setColor(l8c.v0(null, rxcVar.B1, false));
            canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), l8c.q0);
        }
        if (i3 > 0) {
            l8c.q0.setColor(rxcVar.y1);
        }
        if (i3 > cn.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (cn.B(l8c.u0(l8c.b5, rxcVar.K0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (cn.B(l8c.s(l8c.u0(l8c.m8, rxcVar.K0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cn.r3(rxcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            rxc rxcVar = this.e;
            if (y < rxcVar.w1) {
                rxcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.H0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        rxc rxcVar = this.e;
        bea beaVar = rxcVar.m1;
        int i3 = rxcVar.v0;
        setPadding(i3, cn.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (rxcVar.d) {
            M = cn.M(8.0f);
            rxcVar.n0(false);
            int i4 = rxcVar.w1;
            if (i4 != 0) {
                float f = i4;
                this.b = f;
                setTranslationY(f);
                ValueAnimator valueAnimator = this.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, 0.0f);
                this.a = ofFloat;
                ofFloat.addUpdateListener(new usb(this, (byte) 20));
                this.a.setDuration(250L);
                this.a.setInterpolator(kb.w);
                this.a.addListener(new qib(this, (byte) 24));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + cn.M(8.0f);
            rxcVar.s0 = true;
        }
        if (beaVar.getPaddingTop() != M) {
            this.c = true;
            beaVar.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }
}
