package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class m40 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final y40 e;

    public m40(y40 y40Var, Activity activity) {
        super(activity);
        this.e = y40Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new i00(this, (byte) 1));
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
        y40 y40Var = this.e;
        g40 g40Var = y40Var.q1;
        n40 n40Var = y40Var.l1;
        boolean z = y40Var.m2;
        if (y40Var.p2.size() <= 1) {
            y40Var.t0.setBounds(0, (getMeasuredHeight() - y40Var.w1.getMeasuredHeight()) - y40Var.u0, getMeasuredWidth(), getMeasuredHeight());
            y40Var.t0.draw(canvas);
            if (z) {
                n40Var.setVisibility(8);
            }
        } else if (g40Var.getVisibility() == 0) {
            int M = an.M(13.0f);
            int translationY = (int) (g40Var.getTranslationY() + ((y40Var.s2 - y40Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + an.M(10.0f);
            }
            int M2 = an.M(20.0f) + translationY;
            int M3 = an.M(15.0f) + getMeasuredHeight();
            int i = y40Var.u0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = an.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - y40Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * an.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            y40Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            y40Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                ord.q0.setColor(ord.u0(ord.b5, y40Var.K0));
                f4 = 4.0f;
                rectF.set(y40Var.v0, y40Var.u0 + i4, getMeasuredWidth() - y40Var.v0, an.M(24.0f) + y40Var.u0 + i4);
                canvas.drawRoundRect(rectF, an.M(12.0f) * f2, an.M(12.0f) * f2, ord.q0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = an.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, an.M(f4) + i5);
                int u0 = ord.u0(ord.rj, y40Var.K0);
                int alpha = Color.alpha(u0);
                ord.q0.setColor(u0);
                ord.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
            }
            if (z) {
                n40Var.setVisibility(0);
                int i6 = (i4 - an.m) - y40Var.u0;
                float max = Math.max(0.0f, kl4.z(1.0f, y40Var.J2, an.M(6.0f), an.M(f3) + i6) - n40Var.getTop());
                n40Var.setTranslationY(max);
                y40Var.m1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m40.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        y40 y40Var = this.e;
        y40Var.Q0();
        y40Var.P0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        y40 y40Var = this.e;
        b40 b40Var = y40Var.w1;
        b40 b40Var2 = y40Var.a2;
        g40 g40Var = y40Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (b40Var2.getTag() != null) {
                y40Var.M0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!y40Var.o1 && !y40Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        b40Var.setVisibility(i3);
        y40Var.n1.setVisibility(b40Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) g40Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + an.m;
        ((FrameLayout.LayoutParams) y40Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + an.m;
        ((FrameLayout.LayoutParams) b40Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!y40Var.E0() && !y40Var.r2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = an.M(179 + i4);
        if (y40Var.p2.size() > 1) {
            M2 += (an.M(56.0f) * y40Var.p2.size()) + y40Var.u0;
        }
        if (!y40Var.p1 && !y40Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = an.M(8.0f) + (paddingTop - M2);
            if (!y40Var.E0() && !y40Var.r2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - an.M(i5 + 329)) {
                if (y40Var.E0() || y40Var.r2) {
                    i6 = 0;
                }
                M = paddingTop - an.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = an.M(8.0f);
        }
        if (y40Var.n2) {
            M = 0;
        }
        if (g40Var.getPaddingTop() != M) {
            if (y40Var.p1 && y40Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = g40Var.getPaddingBottom();
            }
            g40Var.setPadding(0, M, 0, paddingBottom);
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
