package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class bkc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final ekc e;

    public bkc(ekc ekcVar, Context context) {
        super(context);
        this.e = ekcVar;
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
        ekc ekcVar = this.e;
        Drawable drawable = ekcVar.m1;
        RectF rectF = ekcVar.s1;
        int M = am.M(6.0f) + (ekcVar.t1 - ekcVar.r0);
        int M2 = (ekcVar.t1 - ekcVar.r0) - am.M(13.0f);
        int M3 = am.M(50.0f) + getMeasuredHeight();
        int i4 = ekcVar.r0;
        int i5 = am.m;
        int i6 = M2 + i5;
        int i7 = M + i5;
        int i8 = (M3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = am.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - ekcVar.r0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / am.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + ekcVar.r0 + i6;
        float f2 = am.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - ekcVar.r0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!ekcVar.I1) {
            if (f != 1.0f) {
                jwb.s0.setColor(ekcVar.v1);
                rectF.set(ekcVar.s0, ekcVar.r0 + i6, getMeasuredWidth() - ekcVar.s0, am.M(24.0f) + ekcVar.r0 + i6);
                canvas.drawRoundRect(rectF, am.M(12.0f) * f, am.M(12.0f) * f, jwb.s0);
            }
            int M4 = am.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i7, (getMeasuredWidth() + M4) / 2, am.M(4.0f) + i7);
            jwb.s0.setColor(jwb.x0(null, ekcVar.y1, false));
            canvas.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), jwb.s0);
        }
        if (i3 > 0) {
            jwb.s0.setColor(ekcVar.v1);
        }
        if (i3 > am.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (am.B(jwb.w0(jwb.h5, ekcVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (am.B(jwb.v(jwb.w0(jwb.s8, ekcVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            am.q3(ekcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            ekc ekcVar = this.e;
            if (y < ekcVar.t1) {
                ekcVar.dismiss();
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
        ekc ekcVar = this.e;
        k3a k3aVar = ekcVar.j1;
        int i3 = ekcVar.s0;
        setPadding(i3, am.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (ekcVar.d) {
            M = am.M(8.0f);
            ekcVar.n0(false);
            int i4 = ekcVar.t1;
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
                ofFloat.addUpdateListener(new pmb(this, (byte) 16));
                this.a.setDuration(250L);
                this.a.setInterpolator(jb.w);
                this.a.addListener(new ocb(this, (byte) 20));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + am.M(8.0f);
            ekcVar.p0 = true;
        }
        if (k3aVar.getPaddingTop() != M) {
            this.c = true;
            k3aVar.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.I && super.onTouchEvent(motionEvent)) {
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
