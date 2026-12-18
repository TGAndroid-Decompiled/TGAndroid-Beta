package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class n30 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final z30 e;

    public n30(z30 z30Var, Activity activity) {
        super(activity);
        this.e = z30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new iz(this, (byte) 1));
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
        z30 z30Var = this.e;
        h30 h30Var = z30Var.q1;
        o30 o30Var = z30Var.l1;
        boolean z = z30Var.m2;
        if (z30Var.p2.size() <= 1) {
            z30Var.t0.setBounds(0, (getMeasuredHeight() - z30Var.w1.getMeasuredHeight()) - z30Var.u0, getMeasuredWidth(), getMeasuredHeight());
            z30Var.t0.draw(canvas);
            if (z) {
                o30Var.setVisibility(8);
            }
        } else if (h30Var.getVisibility() == 0) {
            int M = cm.M(13.0f);
            int translationY = (int) (h30Var.getTranslationY() + ((z30Var.s2 - z30Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + cm.M(10.0f);
            }
            int M2 = cm.M(20.0f) + translationY;
            int M3 = cm.M(15.0f) + getMeasuredHeight();
            int i = z30Var.u0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = cm.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - z30Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * cm.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            z30Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            z30Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                j6c.q0.setColor(j6c.u0(j6c.b5, z30Var.K0));
                f4 = 4.0f;
                rectF.set(z30Var.v0, z30Var.u0 + i4, getMeasuredWidth() - z30Var.v0, cm.M(24.0f) + z30Var.u0 + i4);
                canvas.drawRoundRect(rectF, cm.M(12.0f) * f2, cm.M(12.0f) * f2, j6c.q0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = cm.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, cm.M(f4) + i5);
                int u0 = j6c.u0(j6c.rj, z30Var.K0);
                int alpha = Color.alpha(u0);
                j6c.q0.setColor(u0);
                j6c.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
            }
            if (z) {
                o30Var.setVisibility(0);
                int i6 = (i4 - cm.m) - z30Var.u0;
                float max = Math.max(0.0f, nk4.z(1.0f, z30Var.J2, cm.M(6.0f), cm.M(f3) + i6) - o30Var.getTop());
                o30Var.setTranslationY(max);
                z30Var.m1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n30.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z30 z30Var = this.e;
        z30Var.P0();
        z30Var.O0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        z30 z30Var = this.e;
        c30 c30Var = z30Var.w1;
        c30 c30Var2 = z30Var.a2;
        h30 h30Var = z30Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (c30Var2.getTag() != null) {
                z30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!z30Var.o1 && !z30Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        c30Var.setVisibility(i3);
        z30Var.n1.setVisibility(c30Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) h30Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cm.m;
        ((FrameLayout.LayoutParams) z30Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cm.m;
        ((FrameLayout.LayoutParams) c30Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!z30Var.D0() && !z30Var.r2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = cm.M(179 + i4);
        if (z30Var.p2.size() > 1) {
            M2 += (cm.M(56.0f) * z30Var.p2.size()) + z30Var.u0;
        }
        if (!z30Var.p1 && !z30Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = cm.M(8.0f) + (paddingTop - M2);
            if (!z30Var.D0() && !z30Var.r2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - cm.M(i5 + 329)) {
                if (z30Var.D0() || z30Var.r2) {
                    i6 = 0;
                }
                M = paddingTop - cm.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = cm.M(8.0f);
        }
        if (z30Var.n2) {
            M = 0;
        }
        if (h30Var.getPaddingTop() != M) {
            if (z30Var.p1 && z30Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = h30Var.getPaddingBottom();
            }
            h30Var.setPadding(0, M, 0, paddingBottom);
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
