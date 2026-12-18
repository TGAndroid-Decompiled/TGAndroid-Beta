package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class cvc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final fvc e;

    public cvc(fvc fvcVar, Context context) {
        super(context);
        this.e = fvcVar;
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
        fvc fvcVar = this.e;
        Drawable drawable = fvcVar.p1;
        RectF rectF = fvcVar.v1;
        int M = cm.M(6.0f) + (fvcVar.w1 - fvcVar.u0);
        int M2 = (fvcVar.w1 - fvcVar.u0) - cm.M(13.0f);
        int M3 = cm.M(50.0f) + getMeasuredHeight();
        int i4 = fvcVar.u0;
        int i5 = cm.m;
        int i6 = M2 + i5;
        int i7 = M + i5;
        int i8 = (M3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = cm.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - fvcVar.u0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / cm.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + fvcVar.u0 + i6;
        float f2 = cm.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - fvcVar.u0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!fvcVar.L1) {
            if (f != 1.0f) {
                j6c.q0.setColor(fvcVar.y1);
                rectF.set(fvcVar.v0, fvcVar.u0 + i6, getMeasuredWidth() - fvcVar.v0, cm.M(24.0f) + fvcVar.u0 + i6);
                canvas.drawRoundRect(rectF, cm.M(12.0f) * f, cm.M(12.0f) * f, j6c.q0);
            }
            int M4 = cm.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i7, (getMeasuredWidth() + M4) / 2, cm.M(4.0f) + i7);
            j6c.q0.setColor(j6c.v0(null, fvcVar.B1, false));
            canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
        }
        if (i3 > 0) {
            j6c.q0.setColor(fvcVar.y1);
        }
        if (i3 > cm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (cm.B(j6c.u0(j6c.b5, fvcVar.K0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (cm.B(j6c.s(j6c.u0(j6c.m8, fvcVar.K0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cm.q3(fvcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            fvc fvcVar = this.e;
            if (y < fvcVar.w1) {
                fvcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.G0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        fvc fvcVar = this.e;
        mca mcaVar = fvcVar.m1;
        int i3 = fvcVar.v0;
        setPadding(i3, cm.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (fvcVar.d) {
            M = cm.M(8.0f);
            fvcVar.m0(false);
            int i4 = fvcVar.w1;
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
                ofFloat.addUpdateListener(new grb(this, (byte) 19));
                this.a.setDuration(250L);
                this.a.setInterpolator(kb.w);
                this.a.addListener(new ckb(this, (byte) 22));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + cm.M(8.0f);
            fvcVar.s0 = true;
        }
        if (mcaVar.getPaddingTop() != M) {
            this.c = true;
            mcaVar.setPadding(0, M, 0, 0);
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
