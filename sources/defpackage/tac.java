package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
public final class tac extends wra {
    public final Paint m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public ValueAnimator q0;
    public float r0;
    public final float[] s0;
    public boolean t0;
    public final uac u0;

    public tac(uac uacVar, Context context) {
        super(context, null);
        this.u0 = uacVar;
        this.m0 = new Paint(1);
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
        this.r0 = 0.0f;
        this.s0 = new float[8];
        setWillNotDraw(false);
        int i = uacVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new sac(this));
    }

    public final float X() {
        uac uacVar = this.u0;
        return Math.min(1.0f, Math.max(0.0f, uacVar.k1 / (uacVar.h1 * 2.0f)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        Canvas canvas2;
        int v0;
        int max;
        boolean z3;
        float f;
        float f2;
        uac uacVar = this.u0;
        ibc ibcVar = uacVar.j1;
        int i = uacVar.h1;
        GradientDrawable gradientDrawable = uacVar.i1;
        float X = X();
        boolean z4 = false;
        if (X == 0.0f && !uacVar.I) {
            z = true;
        } else {
            z = false;
        }
        if (this.p0 != z) {
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.p0 = z;
            ValueAnimator valueAnimator2 = this.q0;
            float f3 = this.r0;
            if (valueAnimator2 == null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                this.q0 = ofFloat;
                ofFloat.addUpdateListener(new a2c(this, (byte) 7));
                this.q0.setDuration(200L);
            } else {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                valueAnimator2.setFloatValues(f3, f);
            }
            this.q0.start();
        }
        if (this.r0 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.t0 != z2) {
            this.t0 = z2;
            if (gl.B(etb.v0(etb.h5, uacVar.H0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (gl.B(etb.v(etb.v0(etb.s8, uacVar.H0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            gl.o3(uacVar.getWindow(), z3);
        }
        if (this.r0 > 0.0f) {
            int v02 = etb.v0(etb.h5, uacVar.H0);
            Paint paint = this.m0;
            paint.setColor(v02);
            float max2 = (int) Math.max(0.0f, ibcVar.getTranslationY() + (gl.m - i) + ((1.0f - X()) * i) + uacVar.k1 + gl.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(uacVar.s0, gl.V1(this.r0, max, -gl.m), getMeasuredWidth() - uacVar.s0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (ibcVar.getTranslationY() + gl.m) - i);
        int M = gl.M(36.0f);
        int M2 = gl.M(4.0f);
        int i2 = (int) ((1.0f - X) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(gl.M(2.0f));
        gradientDrawable.setColor(yn2.o(etb.v0(etb.zj, uacVar.H0), (int) (Color.alpha(v0) * X)));
        gradientDrawable.setBounds((getWidth() - M) / 2, nm9.v(10.0f, uacVar.k1, i2), (getWidth() + M) / 2, gl.M(10.0f) + uacVar.k1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public final float getTranslationY() {
        return this.u0.j1.getTranslationY();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gl.e3(new hxb(this, (byte) 12), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        uac uacVar = this.u0;
        GradientDrawable gradientDrawable = uacVar.i1;
        ibc ibcVar = uacVar.j1;
        if (ibcVar.c()) {
            uacVar.k1 = ibcVar.getContentTopOffset();
            uacVar.b.invalidate();
        }
        super.onDraw(canvas);
        float X = X();
        int i2 = uacVar.h1;
        int i3 = (int) ((1.0f - X) * i2);
        int i4 = gl.m - i2;
        canvas.save();
        canvas.translate(0.0f, ibcVar.getTranslationY() + i4);
        Drawable drawable = uacVar.q0;
        int i5 = (uacVar.k1 - uacVar.r0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        uacVar.q0.draw(canvas);
        if (X > 0.0f && X < 1.0f) {
            float M = gl.M(12.0f) * X;
            gradientDrawable.setColor(etb.v0(etb.h5, uacVar.H0));
            float[] fArr = this.s0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(uacVar.s0, uacVar.k1 + i3, getWidth() - uacVar.s0, gl.M(24.0f) + uacVar.k1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            uac uacVar = this.u0;
            if (uacVar.k1 != 0 && motionEvent.getY() < uacVar.k1) {
                uacVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = gl.m;
        int Q = Q();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + Q) * 0.2f);
        this.o0 = true;
        int M = gl.M(20.0f);
        uac uacVar = this.u0;
        ibc ibcVar = uacVar.j1;
        if (Q > M) {
            ibcVar.a(true);
            uacVar.p0 = false;
            this.n0 = true;
        } else {
            ibcVar.a(false);
            uacVar.p0 = true;
            this.n0 = false;
        }
        ibcVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = uacVar.s0;
            setPadding(i6, i5, i6, 0);
        }
        this.o0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.u0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (!this.o0) {
            super.requestLayout();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        this.u0.j1.setTranslationY(f);
        invalidate();
    }
}
