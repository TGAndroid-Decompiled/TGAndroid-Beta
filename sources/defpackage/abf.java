package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class abf extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final cbf e;

    public abf(cbf cbfVar, Context context) {
        super(context);
        this.e = cbfVar;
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
        cbf cbfVar = this.e;
        Drawable drawable = cbfVar.p1;
        RectF rectF = cbfVar.v1;
        int M = nm.M(6.0f) + (cbfVar.w1 - cbfVar.u0);
        int M2 = (cbfVar.w1 - cbfVar.u0) - nm.M(13.0f);
        int M3 = nm.M(50.0f) + getMeasuredHeight();
        int i4 = cbfVar.u0;
        int i5 = nm.m;
        int i6 = M2 + i5;
        int i7 = M + i5;
        int i8 = (M3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = nm.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - cbfVar.u0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / nm.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + cbfVar.u0 + i6;
        float f2 = nm.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - cbfVar.u0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!cbfVar.L1) {
            if (f != 1.0f) {
                yle.q0.setColor(cbfVar.y1);
                rectF.set(cbfVar.v0, cbfVar.u0 + i6, getMeasuredWidth() - cbfVar.v0, nm.M(24.0f) + cbfVar.u0 + i6);
                canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, yle.q0);
            }
            int M4 = nm.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i7, (getMeasuredWidth() + M4) / 2, nm.M(4.0f) + i7);
            yle.q0.setColor(yle.v0(null, cbfVar.B1, false));
            canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), yle.q0);
        }
        if (i3 > 0) {
            yle.q0.setColor(cbfVar.y1);
        }
        if (i3 > nm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (nm.B(yle.u0(yle.b5, cbfVar.K0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (nm.B(yle.s(yle.u0(yle.m8, cbfVar.K0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            nm.s3(cbfVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            cbf cbfVar = this.e;
            if (y < cbfVar.w1) {
                cbfVar.dismiss();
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
        cbf cbfVar = this.e;
        le8 le8Var = cbfVar.m1;
        int i3 = cbfVar.v0;
        setPadding(i3, nm.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (cbfVar.d) {
            M = nm.M(8.0f);
            cbfVar.o0(false);
            int i4 = cbfVar.w1;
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
                ofFloat.addUpdateListener(new jib(this, (byte) 21));
                this.a.setDuration(250L);
                this.a.setInterpolator(ib.w);
                this.a.addListener(new eza(this, (byte) 26));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + nm.M(8.0f);
            cbfVar.s0 = true;
        }
        if (le8Var.getPaddingTop() != M) {
            this.c = true;
            le8Var.setPadding(0, M, 0, 0);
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
