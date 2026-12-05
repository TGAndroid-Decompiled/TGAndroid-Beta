package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class u20 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final g30 e;

    public u20(g30 g30Var, Activity activity) {
        super(activity);
        this.e = g30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new ty(this, (byte) 1));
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
        g30 g30Var = this.e;
        o20 o20Var = g30Var.n1;
        v20 v20Var = g30Var.i1;
        boolean z = g30Var.j2;
        if (g30Var.m2.size() <= 1) {
            g30Var.q0.setBounds(0, (getMeasuredHeight() - g30Var.t1.getMeasuredHeight()) - g30Var.r0, getMeasuredWidth(), getMeasuredHeight());
            g30Var.q0.draw(canvas);
            if (z) {
                v20Var.setVisibility(8);
            }
        } else if (o20Var.getVisibility() == 0) {
            int M = pl.M(13.0f);
            int translationY = (int) (o20Var.getTranslationY() + ((g30Var.p2 - g30Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + pl.M(10.0f);
            }
            int M2 = pl.M(20.0f) + translationY;
            int M3 = pl.M(15.0f) + getMeasuredHeight();
            int i = g30Var.r0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = pl.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - g30Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * pl.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            g30Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            g30Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                lvb.s0.setColor(lvb.v0(lvb.h5, g30Var.H0));
                f4 = 4.0f;
                rectF.set(g30Var.s0, g30Var.r0 + i4, getMeasuredWidth() - g30Var.s0, pl.M(24.0f) + g30Var.r0 + i4);
                canvas.drawRoundRect(rectF, pl.M(12.0f) * f2, pl.M(12.0f) * f2, lvb.s0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = pl.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, pl.M(f4) + i5);
                int v0 = lvb.v0(lvb.zj, g30Var.H0);
                int alpha = Color.alpha(v0);
                lvb.s0.setColor(v0);
                lvb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
            }
            if (z) {
                v20Var.setVisibility(0);
                int i6 = (i4 - pl.m) - g30Var.r0;
                float max = Math.max(0.0f, tg4.A(1.0f, g30Var.G2, pl.M(6.0f), pl.M(f3) + i6) - v20Var.getTop());
                v20Var.setTranslationY(max);
                g30Var.j1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u20.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g30 g30Var = this.e;
        g30Var.P0();
        g30Var.O0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        g30 g30Var = this.e;
        j20 j20Var = g30Var.t1;
        j20 j20Var2 = g30Var.X1;
        o20 o20Var = g30Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (j20Var2.getTag() != null) {
                g30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!g30Var.l1 && !g30Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        j20Var.setVisibility(i3);
        g30Var.k1.setVisibility(j20Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) o20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pl.m;
        ((FrameLayout.LayoutParams) g30Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pl.m;
        ((FrameLayout.LayoutParams) j20Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!g30Var.D0() && !g30Var.o2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = pl.M(179 + i4);
        if (g30Var.m2.size() > 1) {
            M2 += (pl.M(56.0f) * g30Var.m2.size()) + g30Var.r0;
        }
        if (!g30Var.m1 && !g30Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = pl.M(8.0f) + (paddingTop - M2);
            if (!g30Var.D0() && !g30Var.o2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - pl.M(i5 + 329)) {
                if (g30Var.D0() || g30Var.o2) {
                    i6 = 0;
                }
                M = paddingTop - pl.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = pl.M(8.0f);
        }
        if (g30Var.k2) {
            M = 0;
        }
        if (o20Var.getPaddingTop() != M) {
            if (g30Var.m1 && g30Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = o20Var.getPaddingBottom();
            }
            o20Var.setPadding(0, M, 0, paddingBottom);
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
