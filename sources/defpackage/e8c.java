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
public final class e8c extends jpa {
    public final Paint g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public ValueAnimator k0;
    public float l0;
    public final float[] m0;
    public boolean n0;
    public final f8c o0;

    public e8c(f8c f8cVar, Context context) {
        super(context, null);
        this.o0 = f8cVar;
        this.g0 = new Paint(1);
        this.h0 = false;
        this.i0 = false;
        this.j0 = false;
        this.l0 = 0.0f;
        this.m0 = new float[8];
        setWillNotDraw(false);
        int i = f8cVar.u0;
        setPadding(i, 0, i, 0);
        setDelegate(new d8c(this));
    }

    public final float X() {
        f8c f8cVar = this.o0;
        return Math.min(1.0f, Math.max(0.0f, f8cVar.o1 / (f8cVar.l1 * 2.0f)));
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
        f8c f8cVar = this.o0;
        t8c t8cVar = f8cVar.n1;
        int i = f8cVar.l1;
        GradientDrawable gradientDrawable = f8cVar.m1;
        float X = X();
        boolean z4 = false;
        if (X == 0.0f && !f8cVar.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.j0 != z) {
            ValueAnimator valueAnimator = this.k0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = z;
            ValueAnimator valueAnimator2 = this.k0;
            float f3 = this.l0;
            if (valueAnimator2 == null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                this.k0 = ofFloat;
                ofFloat.addUpdateListener(new h2c(this, (byte) 3));
                this.k0.setDuration(200L);
            } else {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                valueAnimator2.setFloatValues(f3, f);
            }
            this.k0.start();
        }
        if (this.l0 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n0 != z2) {
            this.n0 = z2;
            if (gl.B(pqb.v0(pqb.h5, f8cVar.J0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (gl.B(pqb.v(pqb.v0(pqb.s8, f8cVar.J0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            gl.o3(f8cVar.getWindow(), z3);
        }
        if (this.l0 > 0.0f) {
            int v02 = pqb.v0(pqb.h5, f8cVar.J0);
            Paint paint = this.g0;
            paint.setColor(v02);
            float max2 = (int) Math.max(0.0f, t8cVar.getTranslationY() + (gl.m - i) + ((1.0f - X()) * i) + f8cVar.o1 + gl.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(f8cVar.u0, gl.V1(this.l0, max, -gl.m), getMeasuredWidth() - f8cVar.u0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (t8cVar.getTranslationY() + gl.m) - i);
        int M = gl.M(36.0f);
        int M2 = gl.M(4.0f);
        int i2 = (int) ((1.0f - X) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(gl.M(2.0f));
        gradientDrawable.setColor(en2.o(pqb.v0(pqb.zj, f8cVar.J0), (int) (Color.alpha(v0) * X)));
        gradientDrawable.setBounds((getWidth() - M) / 2, ck9.w(10.0f, f8cVar.o1, i2), (getWidth() + M) / 2, gl.M(10.0f) + f8cVar.o1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public final float getTranslationY() {
        return this.o0.n1.getTranslationY();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gl.e3(new l1c(this, (byte) 6), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        f8c f8cVar = this.o0;
        GradientDrawable gradientDrawable = f8cVar.m1;
        t8c t8cVar = f8cVar.n1;
        if (t8cVar.c()) {
            f8cVar.o1 = t8cVar.getContentTopOffset();
            f8cVar.b.invalidate();
        }
        super.onDraw(canvas);
        float X = X();
        int i2 = f8cVar.l1;
        int i3 = (int) ((1.0f - X) * i2);
        int i4 = gl.m - i2;
        canvas.save();
        canvas.translate(0.0f, t8cVar.getTranslationY() + i4);
        Drawable drawable = f8cVar.s0;
        int i5 = (f8cVar.o1 - f8cVar.t0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        f8cVar.s0.draw(canvas);
        if (X > 0.0f && X < 1.0f) {
            float M = gl.M(12.0f) * X;
            gradientDrawable.setColor(pqb.v0(pqb.h5, f8cVar.J0));
            float[] fArr = this.m0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(f8cVar.u0, f8cVar.o1 + i3, getWidth() - f8cVar.u0, gl.M(24.0f) + f8cVar.o1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            f8c f8cVar = this.o0;
            if (f8cVar.o1 != 0 && motionEvent.getY() < f8cVar.o1) {
                f8cVar.dismiss();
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
        this.i0 = true;
        int M = gl.M(20.0f);
        f8c f8cVar = this.o0;
        t8c t8cVar = f8cVar.n1;
        if (Q > M) {
            t8cVar.a(true);
            f8cVar.r0 = false;
            this.h0 = true;
        } else {
            t8cVar.a(false);
            f8cVar.r0 = true;
            this.h0 = false;
        }
        t8cVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = f8cVar.u0;
            setPadding(i6, i5, i6, 0);
        }
        this.i0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.o0.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (!this.i0) {
            super.requestLayout();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        this.o0.n1.setTranslationY(f);
        invalidate();
    }
}
