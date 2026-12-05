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
public final class bdc extends bua {
    public final Paint q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public ValueAnimator u0;
    public float v0;
    public final float[] w0;
    public boolean x0;
    public final cdc y0;

    public bdc(cdc cdcVar, Context context) {
        super(context, null);
        this.y0 = cdcVar;
        this.q0 = new Paint(1);
        this.r0 = false;
        this.s0 = false;
        this.t0 = false;
        this.v0 = 0.0f;
        this.w0 = new float[8];
        setWillNotDraw(false);
        int i = cdcVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new adc(this));
    }

    public final float Z() {
        cdc cdcVar = this.y0;
        return Math.min(1.0f, Math.max(0.0f, cdcVar.k1 / (cdcVar.h1 * 2.0f)));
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
        cdc cdcVar = this.y0;
        qdc qdcVar = cdcVar.j1;
        int i = cdcVar.h1;
        GradientDrawable gradientDrawable = cdcVar.i1;
        float Z = Z();
        boolean z4 = false;
        if (Z == 0.0f && !cdcVar.I) {
            z = true;
        } else {
            z = false;
        }
        if (this.t0 != z) {
            ValueAnimator valueAnimator = this.u0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.t0 = z;
            ValueAnimator valueAnimator2 = this.u0;
            float f3 = this.v0;
            if (valueAnimator2 == null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                this.u0 = ofFloat;
                ofFloat.addUpdateListener(new wwb(this, (byte) 11));
                this.u0.setDuration(200L);
            } else {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                valueAnimator2.setFloatValues(f3, f);
            }
            this.u0.start();
        }
        if (this.v0 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.x0 != z2) {
            this.x0 = z2;
            if (pl.B(lvb.v0(lvb.h5, cdcVar.H0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (pl.B(lvb.v(lvb.v0(lvb.s8, cdcVar.H0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            pl.p3(cdcVar.getWindow(), z3);
        }
        if (this.v0 > 0.0f) {
            int v02 = lvb.v0(lvb.h5, cdcVar.H0);
            Paint paint = this.q0;
            paint.setColor(v02);
            float max2 = (int) Math.max(0.0f, qdcVar.getTranslationY() + (pl.m - i) + ((1.0f - Z()) * i) + cdcVar.k1 + pl.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(cdcVar.s0, pl.W1(this.v0, max, -pl.m), getMeasuredWidth() - cdcVar.s0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (qdcVar.getTranslationY() + pl.m) - i);
        int M = pl.M(36.0f);
        int M2 = pl.M(4.0f);
        int i2 = (int) ((1.0f - Z) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(pl.M(2.0f));
        gradientDrawable.setColor(mo2.o(lvb.v0(lvb.zj, cdcVar.H0), (int) (Color.alpha(v0) * Z)));
        gradientDrawable.setBounds((getWidth() - M) / 2, io9.v(10.0f, cdcVar.k1, i2), (getWidth() + M) / 2, pl.M(10.0f) + cdcVar.k1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public final float getTranslationY() {
        return this.y0.j1.getTranslationY();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        pl.f3(new pub(this, (byte) 16), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        cdc cdcVar = this.y0;
        GradientDrawable gradientDrawable = cdcVar.i1;
        qdc qdcVar = cdcVar.j1;
        if (qdcVar.c()) {
            cdcVar.k1 = qdcVar.getContentTopOffset();
            cdcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float Z = Z();
        int i2 = cdcVar.h1;
        int i3 = (int) ((1.0f - Z) * i2);
        int i4 = pl.m - i2;
        canvas.save();
        canvas.translate(0.0f, qdcVar.getTranslationY() + i4);
        Drawable drawable = cdcVar.q0;
        int i5 = (cdcVar.k1 - cdcVar.r0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        cdcVar.q0.draw(canvas);
        if (Z > 0.0f && Z < 1.0f) {
            float M = pl.M(12.0f) * Z;
            gradientDrawable.setColor(lvb.v0(lvb.h5, cdcVar.H0));
            float[] fArr = this.w0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(cdcVar.s0, cdcVar.k1 + i3, getWidth() - cdcVar.s0, pl.M(24.0f) + cdcVar.k1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            cdc cdcVar = this.y0;
            if (cdcVar.k1 != 0 && motionEvent.getY() < cdcVar.k1) {
                cdcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = pl.m;
        int R = R();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + R) * 0.2f);
        this.s0 = true;
        int M = pl.M(20.0f);
        cdc cdcVar = this.y0;
        qdc qdcVar = cdcVar.j1;
        if (R > M) {
            qdcVar.a(true);
            cdcVar.p0 = false;
            this.r0 = true;
        } else {
            qdcVar.a(false);
            cdcVar.p0 = true;
            this.r0 = false;
        }
        qdcVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = cdcVar.s0;
            setPadding(i6, i5, i6, 0);
        }
        this.s0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.y0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (!this.s0) {
            super.requestLayout();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        this.y0.j1.setTranslationY(f);
        invalidate();
    }
}
