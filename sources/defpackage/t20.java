package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class t20 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final f30 e;

    public t20(f30 f30Var, Activity activity) {
        super(activity);
        this.e = f30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new sy(this, (byte) 1));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        f30 f30Var = this.e;
        n20 n20Var = f30Var.n1;
        u20 u20Var = f30Var.i1;
        boolean z = f30Var.j2;
        if (f30Var.m2.size() <= 1) {
            f30Var.q0.setBounds(0, (getMeasuredHeight() - f30Var.t1.getMeasuredHeight()) - f30Var.r0, getMeasuredWidth(), getMeasuredHeight());
            f30Var.q0.draw(canvas);
            if (z) {
                u20Var.setVisibility(8);
            }
        } else if (n20Var.getVisibility() == 0) {
            int M = ol.M(13.0f);
            int translationY = (int) (n20Var.getTranslationY() + ((f30Var.p2 - f30Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + ol.M(10.0f);
            }
            int M2 = ol.M(20.0f) + translationY;
            int M3 = ol.M(15.0f) + getMeasuredHeight();
            int i = f30Var.r0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = ol.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - f30Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * ol.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            f30Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            f30Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                wtb.s0.setColor(wtb.v0(wtb.h5, f30Var.H0));
                f4 = 4.0f;
                rectF.set(f30Var.s0, f30Var.r0 + i4, getMeasuredWidth() - f30Var.s0, ol.M(24.0f) + f30Var.r0 + i4);
                canvas.drawRoundRect(rectF, ol.M(12.0f) * f2, ol.M(12.0f) * f2, wtb.s0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = ol.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, ol.M(f4) + i5);
                int v0 = wtb.v0(wtb.zj, f30Var.H0);
                int alpha = Color.alpha(v0);
                wtb.s0.setColor(v0);
                wtb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
            }
            if (z) {
                u20Var.setVisibility(0);
                int i6 = (i4 - ol.m) - f30Var.r0;
                float max = Math.max(0.0f, ig4.A(1.0f, f30Var.G2, ol.M(6.0f), ol.M(f3) + i6) - u20Var.getTop());
                u20Var.setTranslationY(max);
                f30Var.j1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t20.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f30 f30Var = this.e;
        f30Var.P0();
        f30Var.O0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        f30 f30Var = this.e;
        i20 i20Var = f30Var.t1;
        i20 i20Var2 = f30Var.X1;
        n20 n20Var = f30Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (i20Var2.getTag() != null) {
                f30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!f30Var.l1 && !f30Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        i20Var.setVisibility(i3);
        f30Var.k1.setVisibility(i20Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) n20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ol.m;
        ((FrameLayout.LayoutParams) f30Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ol.m;
        ((FrameLayout.LayoutParams) i20Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!f30Var.D0() && !f30Var.o2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = ol.M(179 + i4);
        if (f30Var.m2.size() > 1) {
            M2 += (ol.M(56.0f) * f30Var.m2.size()) + f30Var.r0;
        }
        if (!f30Var.m1 && !f30Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = ol.M(8.0f) + (paddingTop - M2);
            if (!f30Var.D0() && !f30Var.o2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - ol.M(i5 + 329)) {
                if (f30Var.D0() || f30Var.o2) {
                    i6 = 0;
                }
                M = paddingTop - ol.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = ol.M(8.0f);
        }
        if (f30Var.k2) {
            M = 0;
        }
        if (n20Var.getPaddingTop() != M) {
            if (f30Var.m1 && f30Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = n20Var.getPaddingBottom();
            }
            n20Var.setPadding(0, M, 0, paddingBottom);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        getMeasuredHeight();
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
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
