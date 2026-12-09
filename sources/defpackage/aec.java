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
public final class aec extends hva {
    public final Paint T;
    public boolean U;
    public boolean V;
    public boolean W;
    public ValueAnimator a0;
    public float b0;
    public final float[] c0;
    public boolean d0;
    public final bec e0;

    public aec(bec becVar, Context context) {
        super(context, null);
        this.e0 = becVar;
        this.T = new Paint(1);
        this.U = false;
        this.V = false;
        this.W = false;
        this.b0 = 0.0f;
        this.c0 = new float[8];
        setWillNotDraw(false);
        int i = becVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new zdc(this));
    }

    public final float R() {
        bec becVar = this.e0;
        return Math.min(1.0f, Math.max(0.0f, becVar.k1 / (becVar.h1 * 2.0f)));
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
        bec becVar = this.e0;
        pec pecVar = becVar.j1;
        int i = becVar.h1;
        GradientDrawable gradientDrawable = becVar.i1;
        float R = R();
        boolean z4 = false;
        if (R == 0.0f && !becVar.I) {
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
                ofFloat.addUpdateListener(new whb(this, (byte) 15));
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
            if (bm.B(nwb.w0(nwb.h5, becVar.H0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (bm.B(nwb.v(nwb.w0(nwb.s8, becVar.H0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            bm.q3(becVar.getWindow(), z3);
        }
        if (this.b0 > 0.0f) {
            int w02 = nwb.w0(nwb.h5, becVar.H0);
            Paint paint = this.T;
            paint.setColor(w02);
            float max2 = (int) Math.max(0.0f, pecVar.getTranslationY() + (bm.m - i) + ((1.0f - R()) * i) + becVar.k1 + bm.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(becVar.s0, bm.X1(this.b0, max, -bm.m), getMeasuredWidth() - becVar.s0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (pecVar.getTranslationY() + bm.m) - i);
        int M = bm.M(36.0f);
        int M2 = bm.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(bm.M(2.0f));
        gradientDrawable.setColor(vo2.o(nwb.w0(nwb.xj, becVar.H0), (int) (Color.alpha(w0) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, op9.w(10.0f, becVar.k1, i2), (getWidth() + M) / 2, bm.M(10.0f) + becVar.k1 + i2 + M2);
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
        bm.g3(new psb(this, (byte) 22), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        bec becVar = this.e0;
        GradientDrawable gradientDrawable = becVar.i1;
        pec pecVar = becVar.j1;
        if (pecVar.c()) {
            becVar.k1 = pecVar.getContentTopOffset();
            becVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i2 = becVar.h1;
        int i3 = (int) ((1.0f - R) * i2);
        int i4 = bm.m - i2;
        canvas.save();
        canvas.translate(0.0f, pecVar.getTranslationY() + i4);
        Drawable drawable = becVar.q0;
        int i5 = (becVar.k1 - becVar.r0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        becVar.q0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = bm.M(12.0f) * R;
            gradientDrawable.setColor(nwb.w0(nwb.h5, becVar.H0));
            float[] fArr = this.c0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(becVar.s0, becVar.k1 + i3, getWidth() - becVar.s0, bm.M(24.0f) + becVar.k1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            bec becVar = this.e0;
            if (becVar.k1 != 0 && motionEvent.getY() < becVar.k1) {
                becVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = bm.m;
        int J = J();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + J) * 0.2f);
        this.V = true;
        int M = bm.M(20.0f);
        bec becVar = this.e0;
        pec pecVar = becVar.j1;
        if (J > M) {
            pecVar.a(true);
            becVar.p0 = false;
            this.U = true;
        } else {
            pecVar.a(false);
            becVar.p0 = true;
            this.U = false;
        }
        pecVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = becVar.s0;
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
