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
public final class qac extends vra {
    public final Paint m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public ValueAnimator q0;
    public float r0;
    public final float[] s0;
    public boolean t0;
    public final rac u0;

    public qac(rac racVar, Context context) {
        super(context, null);
        this.u0 = racVar;
        this.m0 = new Paint(1);
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
        this.r0 = 0.0f;
        this.s0 = new float[8];
        setWillNotDraw(false);
        int i = racVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new pac(this));
    }

    public final float X() {
        rac racVar = this.u0;
        return Math.min(1.0f, Math.max(0.0f, racVar.k1 / (racVar.h1 * 2.0f)));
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
        rac racVar = this.u0;
        fbc fbcVar = racVar.j1;
        int i = racVar.h1;
        GradientDrawable gradientDrawable = racVar.i1;
        float X = X();
        boolean z4 = false;
        if (X == 0.0f && !racVar.I) {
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
                ofFloat.addUpdateListener(new y1c(this, (byte) 7));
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
            if (gl.B(ctb.v0(ctb.h5, racVar.H0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (gl.B(ctb.v(ctb.v0(ctb.s8, racVar.H0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            gl.o3(racVar.getWindow(), z3);
        }
        if (this.r0 > 0.0f) {
            int v02 = ctb.v0(ctb.h5, racVar.H0);
            Paint paint = this.m0;
            paint.setColor(v02);
            float max2 = (int) Math.max(0.0f, fbcVar.getTranslationY() + (gl.m - i) + ((1.0f - X()) * i) + racVar.k1 + gl.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(racVar.s0, gl.V1(this.r0, max, -gl.m), getMeasuredWidth() - racVar.s0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (fbcVar.getTranslationY() + gl.m) - i);
        int M = gl.M(36.0f);
        int M2 = gl.M(4.0f);
        int i2 = (int) ((1.0f - X) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(gl.M(2.0f));
        gradientDrawable.setColor(yn2.o(ctb.v0(ctb.zj, racVar.H0), (int) (Color.alpha(v0) * X)));
        gradientDrawable.setBounds((getWidth() - M) / 2, mm9.v(10.0f, racVar.k1, i2), (getWidth() + M) / 2, gl.M(10.0f) + racVar.k1 + i2 + M2);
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
        gl.e3(new ixb(this, (byte) 10), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        rac racVar = this.u0;
        GradientDrawable gradientDrawable = racVar.i1;
        fbc fbcVar = racVar.j1;
        if (fbcVar.c()) {
            racVar.k1 = fbcVar.getContentTopOffset();
            racVar.b.invalidate();
        }
        super.onDraw(canvas);
        float X = X();
        int i2 = racVar.h1;
        int i3 = (int) ((1.0f - X) * i2);
        int i4 = gl.m - i2;
        canvas.save();
        canvas.translate(0.0f, fbcVar.getTranslationY() + i4);
        Drawable drawable = racVar.q0;
        int i5 = (racVar.k1 - racVar.r0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        racVar.q0.draw(canvas);
        if (X > 0.0f && X < 1.0f) {
            float M = gl.M(12.0f) * X;
            gradientDrawable.setColor(ctb.v0(ctb.h5, racVar.H0));
            float[] fArr = this.s0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(racVar.s0, racVar.k1 + i3, getWidth() - racVar.s0, gl.M(24.0f) + racVar.k1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            rac racVar = this.u0;
            if (racVar.k1 != 0 && motionEvent.getY() < racVar.k1) {
                racVar.dismiss();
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
        rac racVar = this.u0;
        fbc fbcVar = racVar.j1;
        if (Q > M) {
            fbcVar.a(true);
            racVar.p0 = false;
            this.n0 = true;
        } else {
            fbcVar.a(false);
            racVar.p0 = true;
            this.n0 = false;
        }
        fbcVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = racVar.s0;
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
