package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class i7f extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final k7f e;

    public i7f(k7f k7fVar, Context context) {
        super(context);
        this.e = k7fVar;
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
        k7f k7fVar = this.e;
        Drawable drawable = k7fVar.p1;
        RectF rectF = k7fVar.v1;
        int M = nm.M(6.0f) + (k7fVar.w1 - k7fVar.u0);
        int M2 = (k7fVar.w1 - k7fVar.u0) - nm.M(13.0f);
        int M3 = nm.M(50.0f) + getMeasuredHeight();
        int i4 = k7fVar.u0;
        int i5 = nm.m;
        int i6 = M2 + i5;
        int i7 = M + i5;
        int i8 = (M3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = nm.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - k7fVar.u0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / nm.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + k7fVar.u0 + i6;
        float f2 = nm.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - k7fVar.u0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!k7fVar.L1) {
            if (f != 1.0f) {
                aje.q0.setColor(k7fVar.y1);
                rectF.set(k7fVar.v0, k7fVar.u0 + i6, getMeasuredWidth() - k7fVar.v0, nm.M(24.0f) + k7fVar.u0 + i6);
                canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, aje.q0);
            }
            int M4 = nm.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i7, (getMeasuredWidth() + M4) / 2, nm.M(4.0f) + i7);
            aje.q0.setColor(aje.v0(null, k7fVar.B1, false));
            canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
        }
        if (i3 > 0) {
            aje.q0.setColor(k7fVar.y1);
        }
        if (i3 > nm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (nm.B(aje.u0(aje.b5, k7fVar.K0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (nm.B(aje.s(aje.u0(aje.m8, k7fVar.K0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            nm.s3(k7fVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            k7f k7fVar = this.e;
            if (y < k7fVar.w1) {
                k7fVar.dismiss();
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
        k7f k7fVar = this.e;
        sc8 sc8Var = k7fVar.m1;
        int i3 = k7fVar.v0;
        setPadding(i3, nm.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (k7fVar.d) {
            M = nm.M(8.0f);
            k7fVar.o0(false);
            int i4 = k7fVar.w1;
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
                ofFloat.addUpdateListener(new ogb(this, (byte) 21));
                this.a.setDuration(250L);
                this.a.setInterpolator(ib.w);
                this.a.addListener(new jxa(this, (byte) 26));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + nm.M(8.0f);
            k7fVar.s0 = true;
        }
        if (sc8Var.getPaddingTop() != M) {
            this.c = true;
            sc8Var.setPadding(0, M, 0, 0);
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
