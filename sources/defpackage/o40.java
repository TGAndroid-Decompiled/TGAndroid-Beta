package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class o40 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final a50 e;

    public o40(a50 a50Var, Activity activity) {
        super(activity);
        this.e = a50Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new k00(this, (byte) 1));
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
        a50 a50Var = this.e;
        i40 i40Var = a50Var.q1;
        p40 p40Var = a50Var.l1;
        boolean z = a50Var.m2;
        if (a50Var.p2.size() <= 1) {
            a50Var.t0.setBounds(0, (getMeasuredHeight() - a50Var.w1.getMeasuredHeight()) - a50Var.u0, getMeasuredWidth(), getMeasuredHeight());
            a50Var.t0.draw(canvas);
            if (z) {
                p40Var.setVisibility(8);
            }
        } else if (i40Var.getVisibility() == 0) {
            int M = cn.M(13.0f);
            int translationY = (int) (i40Var.getTranslationY() + ((a50Var.s2 - a50Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + cn.M(10.0f);
            }
            int M2 = cn.M(20.0f) + translationY;
            int M3 = cn.M(15.0f) + getMeasuredHeight();
            int i = a50Var.u0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = cn.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - a50Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * cn.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            a50Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            a50Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                l8c.q0.setColor(l8c.u0(l8c.b5, a50Var.K0));
                f4 = 4.0f;
                rectF.set(a50Var.v0, a50Var.u0 + i4, getMeasuredWidth() - a50Var.v0, cn.M(24.0f) + a50Var.u0 + i4);
                canvas.drawRoundRect(rectF, cn.M(12.0f) * f2, cn.M(12.0f) * f2, l8c.q0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = cn.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, cn.M(f4) + i5);
                int u0 = l8c.u0(l8c.rj, a50Var.K0);
                int alpha = Color.alpha(u0);
                l8c.q0.setColor(u0);
                l8c.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), l8c.q0);
            }
            if (z) {
                p40Var.setVisibility(0);
                int i6 = (i4 - cn.m) - a50Var.u0;
                float max = Math.max(0.0f, rl4.z(1.0f, a50Var.J2, cn.M(6.0f), cn.M(f3) + i6) - p40Var.getTop());
                p40Var.setTranslationY(max);
                a50Var.m1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o40.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a50 a50Var = this.e;
        a50Var.Q0();
        a50Var.P0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        a50 a50Var = this.e;
        d40 d40Var = a50Var.w1;
        d40 d40Var2 = a50Var.a2;
        i40 i40Var = a50Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (d40Var2.getTag() != null) {
                a50Var.M0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!a50Var.o1 && !a50Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        d40Var.setVisibility(i3);
        a50Var.n1.setVisibility(d40Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) i40Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cn.m;
        ((FrameLayout.LayoutParams) a50Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cn.m;
        ((FrameLayout.LayoutParams) d40Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!a50Var.E0() && !a50Var.r2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = cn.M(179 + i4);
        if (a50Var.p2.size() > 1) {
            M2 += (cn.M(56.0f) * a50Var.p2.size()) + a50Var.u0;
        }
        if (!a50Var.p1 && !a50Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = cn.M(8.0f) + (paddingTop - M2);
            if (!a50Var.E0() && !a50Var.r2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - cn.M(i5 + 329)) {
                if (a50Var.E0() || a50Var.r2) {
                    i6 = 0;
                }
                M = paddingTop - cn.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = cn.M(8.0f);
        }
        if (a50Var.n2) {
            M = 0;
        }
        if (i40Var.getPaddingTop() != M) {
            if (a50Var.p1 && a50Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = i40Var.getPaddingBottom();
            }
            i40Var.setPadding(0, M, 0, paddingBottom);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        getMeasuredHeight();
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
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
