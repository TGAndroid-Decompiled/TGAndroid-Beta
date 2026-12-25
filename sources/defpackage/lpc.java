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
public final class lpc extends j5b {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public ValueAnimator e0;
    public float f0;
    public final float[] g0;
    public boolean h0;
    public final mpc i0;

    public lpc(mpc mpcVar, Context context) {
        super(context, null);
        this.i0 = mpcVar;
        this.a0 = new Paint(1);
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.f0 = 0.0f;
        this.g0 = new float[8];
        setWillNotDraw(false);
        int i = mpcVar.v0;
        setPadding(i, 0, i, 0);
        setDelegate(new kpc(this));
    }

    public final float R() {
        mpc mpcVar = this.i0;
        return Math.min(1.0f, Math.max(0.0f, mpcVar.n1 / (mpcVar.k1 * 2.0f)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        Canvas canvas2;
        int u0;
        int max;
        boolean z3;
        float f;
        float f2;
        mpc mpcVar = this.i0;
        aqc aqcVar = mpcVar.m1;
        int i = mpcVar.k1;
        GradientDrawable gradientDrawable = mpcVar.l1;
        float R = R();
        boolean z4 = false;
        if (R == 0.0f && !mpcVar.L) {
            z = true;
        } else {
            z = false;
        }
        if (this.d0 != z) {
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            ValueAnimator valueAnimator2 = this.e0;
            float f3 = this.f0;
            if (valueAnimator2 == null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                this.e0 = ofFloat;
                ofFloat.addUpdateListener(new grb(this, (byte) 18));
                this.e0.setDuration(200L);
            } else {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                valueAnimator2.setFloatValues(f3, f);
            }
            this.e0.start();
        }
        if (this.f0 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.h0 != z2) {
            this.h0 = z2;
            if (cn.B(d7c.u0(d7c.b5, mpcVar.K0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (cn.B(d7c.s(d7c.u0(d7c.m8, mpcVar.K0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            cn.r3(mpcVar.getWindow(), z3);
        }
        if (this.f0 > 0.0f) {
            int u02 = d7c.u0(d7c.b5, mpcVar.K0);
            Paint paint = this.a0;
            paint.setColor(u02);
            float max2 = (int) Math.max(0.0f, aqcVar.getTranslationY() + (cn.m - i) + ((1.0f - R()) * i) + mpcVar.n1 + cn.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(mpcVar.v0, cn.Y1(this.f0, max, -cn.m), getMeasuredWidth() - mpcVar.v0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (aqcVar.getTranslationY() + cn.m) - i);
        int M = cn.M(36.0f);
        int M2 = cn.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(cn.M(2.0f));
        gradientDrawable.setColor(mr2.p(d7c.u0(d7c.rj, mpcVar.K0), (int) (Color.alpha(u0) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, hd9.v(10.0f, mpcVar.n1, i2), (getWidth() + M) / 2, cn.M(10.0f) + mpcVar.n1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public final float getTranslationY() {
        return this.i0.m1.getTranslationY();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        cn.h3(new ulc(this, (byte) 5), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        mpc mpcVar = this.i0;
        GradientDrawable gradientDrawable = mpcVar.l1;
        aqc aqcVar = mpcVar.m1;
        if (aqcVar.c()) {
            mpcVar.n1 = aqcVar.getContentTopOffset();
            mpcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i2 = mpcVar.k1;
        int i3 = (int) ((1.0f - R) * i2);
        int i4 = cn.m - i2;
        canvas.save();
        canvas.translate(0.0f, aqcVar.getTranslationY() + i4);
        Drawable drawable = mpcVar.t0;
        int i5 = (mpcVar.n1 - mpcVar.u0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        mpcVar.t0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = cn.M(12.0f) * R;
            gradientDrawable.setColor(d7c.u0(d7c.b5, mpcVar.K0));
            float[] fArr = this.g0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(mpcVar.v0, mpcVar.n1 + i3, getWidth() - mpcVar.v0, cn.M(24.0f) + mpcVar.n1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            mpc mpcVar = this.i0;
            if (mpcVar.n1 != 0 && motionEvent.getY() < mpcVar.n1) {
                mpcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = cn.m;
        int J = J();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + J) * 0.2f);
        this.c0 = true;
        int M = cn.M(20.0f);
        mpc mpcVar = this.i0;
        aqc aqcVar = mpcVar.m1;
        if (J > M) {
            aqcVar.a(true);
            mpcVar.s0 = false;
            this.b0 = true;
        } else {
            aqcVar.a(false);
            mpcVar.s0 = true;
            this.b0 = false;
        }
        aqcVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = mpcVar.v0;
            setPadding(i6, i5, i6, 0);
        }
        this.c0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.i0.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (!this.c0) {
            super.requestLayout();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        this.i0.m1.setTranslationY(f);
        invalidate();
    }
}
