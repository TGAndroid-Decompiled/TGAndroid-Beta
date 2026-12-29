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
public final class n4f extends uwa {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public ValueAnimator e0;
    public float f0;
    public final float[] g0;
    public boolean h0;
    public final o4f i0;

    public n4f(o4f o4fVar, Context context) {
        super(context, null);
        this.i0 = o4fVar;
        this.a0 = new Paint(1);
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.f0 = 0.0f;
        this.g0 = new float[8];
        setWillNotDraw(false);
        int i = o4fVar.v0;
        setPadding(i, 0, i, 0);
        setDelegate(new m4f(this));
    }

    public final float Q() {
        o4f o4fVar = this.i0;
        return Math.min(1.0f, Math.max(0.0f, o4fVar.n1 / (o4fVar.k1 * 2.0f)));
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
        o4f o4fVar = this.i0;
        y4f y4fVar = o4fVar.m1;
        int i = o4fVar.k1;
        GradientDrawable gradientDrawable = o4fVar.l1;
        float Q = Q();
        boolean z4 = false;
        if (Q == 0.0f && !o4fVar.L) {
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
                ofFloat.addUpdateListener(new jib(this, (byte) 18));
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
            if (nm.B(yle.u0(yle.b5, o4fVar.K0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (nm.B(yle.s(yle.u0(yle.m8, o4fVar.K0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            nm.s3(o4fVar.getWindow(), z3);
        }
        if (this.f0 > 0.0f) {
            int u02 = yle.u0(yle.b5, o4fVar.K0);
            Paint paint = this.a0;
            paint.setColor(u02);
            float max2 = (int) Math.max(0.0f, y4fVar.getTranslationY() + (nm.m - i) + ((1.0f - Q()) * i) + o4fVar.n1 + nm.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(o4fVar.v0, nm.Y1(this.f0, max, -nm.m), getMeasuredWidth() - o4fVar.v0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (y4fVar.getTranslationY() + nm.m) - i);
        int M = nm.M(36.0f);
        int M2 = nm.M(4.0f);
        int i2 = (int) ((1.0f - Q) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(nm.M(2.0f));
        gradientDrawable.setColor(so2.p(yle.u0(yle.rj, o4fVar.K0), (int) (Color.alpha(u0) * Q)));
        gradientDrawable.setBounds((getWidth() - M) / 2, y69.v(10.0f, o4fVar.n1, i2), (getWidth() + M) / 2, nm.M(10.0f) + o4fVar.n1 + i2 + M2);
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
        nm.i3(new axe(this, (byte) 12), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        o4f o4fVar = this.i0;
        GradientDrawable gradientDrawable = o4fVar.l1;
        y4f y4fVar = o4fVar.m1;
        if (y4fVar.c()) {
            o4fVar.n1 = y4fVar.getContentTopOffset();
            o4fVar.b.invalidate();
        }
        super.onDraw(canvas);
        float Q = Q();
        int i2 = o4fVar.k1;
        int i3 = (int) ((1.0f - Q) * i2);
        int i4 = nm.m - i2;
        canvas.save();
        canvas.translate(0.0f, y4fVar.getTranslationY() + i4);
        Drawable drawable = o4fVar.t0;
        int i5 = (o4fVar.n1 - o4fVar.u0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        o4fVar.t0.draw(canvas);
        if (Q > 0.0f && Q < 1.0f) {
            float M = nm.M(12.0f) * Q;
            gradientDrawable.setColor(yle.u0(yle.b5, o4fVar.K0));
            float[] fArr = this.g0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(o4fVar.v0, o4fVar.n1 + i3, getWidth() - o4fVar.v0, nm.M(24.0f) + o4fVar.n1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            o4f o4fVar = this.i0;
            if (o4fVar.n1 != 0 && motionEvent.getY() < o4fVar.n1) {
                o4fVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = nm.m;
        int J = J();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + J) * 0.2f);
        this.c0 = true;
        int M = nm.M(20.0f);
        o4f o4fVar = this.i0;
        y4f y4fVar = o4fVar.m1;
        if (J > M) {
            y4fVar.a(true);
            o4fVar.s0 = false;
            this.b0 = true;
        } else {
            y4fVar.a(false);
            o4fVar.s0 = true;
            this.b0 = false;
        }
        y4fVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = o4fVar.v0;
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
