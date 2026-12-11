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
public final class vdc extends bva {
    public final Paint T;
    public boolean U;
    public boolean V;
    public boolean W;
    public ValueAnimator a0;
    public float b0;
    public final float[] c0;
    public boolean d0;
    public final wdc e0;

    public vdc(wdc wdcVar, Context context) {
        super(context, null);
        this.e0 = wdcVar;
        this.T = new Paint(1);
        this.U = false;
        this.V = false;
        this.W = false;
        this.b0 = 0.0f;
        this.c0 = new float[8];
        setWillNotDraw(false);
        int i = wdcVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new udc(this));
    }

    public final float R() {
        wdc wdcVar = this.e0;
        return Math.min(1.0f, Math.max(0.0f, wdcVar.k1 / (wdcVar.h1 * 2.0f)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        Canvas canvas2;
        int w0;
        int max;
        boolean z3;
        float f;
        float f2;
        wdc wdcVar = this.e0;
        kec kecVar = wdcVar.j1;
        int i = wdcVar.h1;
        GradientDrawable gradientDrawable = wdcVar.i1;
        float R = R();
        boolean z4 = false;
        if (R == 0.0f && !wdcVar.I) {
            z = true;
        } else {
            z = false;
        }
        if (this.W != z) {
            ValueAnimator valueAnimator = this.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.W = z;
            ValueAnimator valueAnimator2 = this.a0;
            float f3 = this.b0;
            if (valueAnimator2 == null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                this.a0 = ofFloat;
                ofFloat.addUpdateListener(new pmb(this, (byte) 13));
                this.a0.setDuration(200L);
            } else {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                valueAnimator2.setFloatValues(f3, f);
            }
            this.a0.start();
        }
        if (this.b0 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.d0 != z2) {
            this.d0 = z2;
            if (am.B(jwb.w0(jwb.h5, wdcVar.H0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (am.B(jwb.v(jwb.w0(jwb.s8, wdcVar.H0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            am.q3(wdcVar.getWindow(), z3);
        }
        if (this.b0 > 0.0f) {
            int w02 = jwb.w0(jwb.h5, wdcVar.H0);
            Paint paint = this.T;
            paint.setColor(w02);
            float max2 = (int) Math.max(0.0f, kecVar.getTranslationY() + (am.m - i) + ((1.0f - R()) * i) + wdcVar.k1 + am.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(wdcVar.s0, am.X1(this.b0, max, -am.m), getMeasuredWidth() - wdcVar.s0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (kecVar.getTranslationY() + am.m) - i);
        int M = am.M(36.0f);
        int M2 = am.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(am.M(2.0f));
        gradientDrawable.setColor(vo2.o(jwb.w0(jwb.xj, wdcVar.H0), (int) (Color.alpha(w0) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, gp9.w(10.0f, wdcVar.k1, i2), (getWidth() + M) / 2, am.M(10.0f) + wdcVar.k1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public final float getTranslationY() {
        return this.e0.j1.getTranslationY();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        am.g3(new hub(this, (byte) 20), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        wdc wdcVar = this.e0;
        GradientDrawable gradientDrawable = wdcVar.i1;
        kec kecVar = wdcVar.j1;
        if (kecVar.c()) {
            wdcVar.k1 = kecVar.getContentTopOffset();
            wdcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i2 = wdcVar.h1;
        int i3 = (int) ((1.0f - R) * i2);
        int i4 = am.m - i2;
        canvas.save();
        canvas.translate(0.0f, kecVar.getTranslationY() + i4);
        Drawable drawable = wdcVar.q0;
        int i5 = (wdcVar.k1 - wdcVar.r0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        wdcVar.q0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = am.M(12.0f) * R;
            gradientDrawable.setColor(jwb.w0(jwb.h5, wdcVar.H0));
            float[] fArr = this.c0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(wdcVar.s0, wdcVar.k1 + i3, getWidth() - wdcVar.s0, am.M(24.0f) + wdcVar.k1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            wdc wdcVar = this.e0;
            if (wdcVar.k1 != 0 && motionEvent.getY() < wdcVar.k1) {
                wdcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = am.m;
        int J = J();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + J) * 0.2f);
        this.V = true;
        int M = am.M(20.0f);
        wdc wdcVar = this.e0;
        kec kecVar = wdcVar.j1;
        if (J > M) {
            kecVar.a(true);
            wdcVar.p0 = false;
            this.U = true;
        } else {
            kecVar.a(false);
            wdcVar.p0 = true;
            this.U = false;
        }
        kecVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = wdcVar.s0;
            setPadding(i6, i5, i6, 0);
        }
        this.V = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (!this.V) {
            super.requestLayout();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        this.e0.j1.setTranslationY(f);
        invalidate();
    }
}
