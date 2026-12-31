package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class s30 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final e40 e;

    public s30(e40 e40Var, Activity activity) {
        super(activity);
        this.e = e40Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new pz(this, (byte) 1));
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
        e40 e40Var = this.e;
        m30 m30Var = e40Var.q1;
        t30 t30Var = e40Var.l1;
        boolean z = e40Var.m2;
        if (e40Var.p2.size() <= 1) {
            e40Var.t0.setBounds(0, (getMeasuredHeight() - e40Var.w1.getMeasuredHeight()) - e40Var.u0, getMeasuredWidth(), getMeasuredHeight());
            e40Var.t0.draw(canvas);
            if (z) {
                t30Var.setVisibility(8);
            }
        } else if (m30Var.getVisibility() == 0) {
            int M = pm.M(13.0f);
            int translationY = (int) (m30Var.getTranslationY() + ((e40Var.s2 - e40Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + pm.M(10.0f);
            }
            int M2 = pm.M(20.0f) + translationY;
            int M3 = pm.M(15.0f) + getMeasuredHeight();
            int i = e40Var.u0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = pm.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - e40Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * pm.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            e40Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            e40Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                ave.q0.setColor(ave.u0(ave.b5, e40Var.K0));
                f4 = 4.0f;
                rectF.set(e40Var.v0, e40Var.u0 + i4, getMeasuredWidth() - e40Var.v0, pm.M(24.0f) + e40Var.u0 + i4);
                canvas.drawRoundRect(rectF, pm.M(12.0f) * f2, pm.M(12.0f) * f2, ave.q0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = pm.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, pm.M(f4) + i5);
                int u0 = ave.u0(ave.rj, e40Var.K0);
                int alpha = Color.alpha(u0);
                ave.q0.setColor(u0);
                ave.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
            }
            if (z) {
                t30Var.setVisibility(0);
                int i6 = (i4 - pm.m) - e40Var.u0;
                float max = Math.max(0.0f, of4.A(1.0f, e40Var.J2, pm.M(6.0f), pm.M(f3) + i6) - t30Var.getTop());
                t30Var.setTranslationY(max);
                e40Var.m1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s30.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e40 e40Var = this.e;
        e40Var.Q0();
        e40Var.P0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        e40 e40Var = this.e;
        h30 h30Var = e40Var.w1;
        h30 h30Var2 = e40Var.a2;
        m30 m30Var = e40Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (h30Var2.getTag() != null) {
                e40Var.M0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!e40Var.o1 && !e40Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        h30Var.setVisibility(i3);
        e40Var.n1.setVisibility(h30Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) m30Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pm.m;
        ((FrameLayout.LayoutParams) e40Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pm.m;
        ((FrameLayout.LayoutParams) h30Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!e40Var.D0() && !e40Var.r2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = pm.M(179 + i4);
        if (e40Var.p2.size() > 1) {
            M2 += (pm.M(56.0f) * e40Var.p2.size()) + e40Var.u0;
        }
        if (!e40Var.p1 && !e40Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = pm.M(8.0f) + (paddingTop - M2);
            if (!e40Var.D0() && !e40Var.r2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - pm.M(i5 + 329)) {
                if (e40Var.D0() || e40Var.r2) {
                    i6 = 0;
                }
                M = paddingTop - pm.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = pm.M(8.0f);
        }
        if (e40Var.n2) {
            M = 0;
        }
        if (m30Var.getPaddingTop() != M) {
            if (e40Var.p1 && e40Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = m30Var.getPaddingBottom();
            }
            m30Var.setPadding(0, M, 0, paddingBottom);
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
