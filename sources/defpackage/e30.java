package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class e30 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final q30 e;

    public e30(q30 q30Var, Activity activity) {
        super(activity);
        this.e = q30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new ez(this, (byte) 1));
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
        q30 q30Var = this.e;
        y20 y20Var = q30Var.n1;
        f30 f30Var = q30Var.i1;
        boolean z = q30Var.j2;
        if (q30Var.m2.size() <= 1) {
            q30Var.q0.setBounds(0, (getMeasuredHeight() - q30Var.t1.getMeasuredHeight()) - q30Var.r0, getMeasuredWidth(), getMeasuredHeight());
            q30Var.q0.draw(canvas);
            if (z) {
                f30Var.setVisibility(8);
            }
        } else if (y20Var.getVisibility() == 0) {
            int M = bm.M(13.0f);
            int translationY = (int) (y20Var.getTranslationY() + ((q30Var.p2 - q30Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + bm.M(10.0f);
            }
            int M2 = bm.M(20.0f) + translationY;
            int M3 = bm.M(15.0f) + getMeasuredHeight();
            int i = q30Var.r0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = bm.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - q30Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * bm.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            q30Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            q30Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                nwb.s0.setColor(nwb.w0(nwb.h5, q30Var.H0));
                f4 = 4.0f;
                rectF.set(q30Var.s0, q30Var.r0 + i4, getMeasuredWidth() - q30Var.s0, bm.M(24.0f) + q30Var.r0 + i4);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f2, bm.M(12.0f) * f2, nwb.s0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = bm.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, bm.M(f4) + i5);
                int w0 = nwb.w0(nwb.xj, q30Var.H0);
                int alpha = Color.alpha(w0);
                nwb.s0.setColor(w0);
                nwb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), nwb.s0);
            }
            if (z) {
                f30Var.setVisibility(0);
                int i6 = (i4 - bm.m) - q30Var.r0;
                float max = Math.max(0.0f, bh4.A(1.0f, q30Var.G2, bm.M(6.0f), bm.M(f3) + i6) - f30Var.getTop());
                f30Var.setTranslationY(max);
                q30Var.j1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e30.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        q30 q30Var = this.e;
        q30Var.P0();
        q30Var.O0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        q30 q30Var = this.e;
        t20 t20Var = q30Var.t1;
        t20 t20Var2 = q30Var.X1;
        y20 y20Var = q30Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (t20Var2.getTag() != null) {
                q30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!q30Var.l1 && !q30Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        t20Var.setVisibility(i3);
        q30Var.k1.setVisibility(t20Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) y20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
        ((FrameLayout.LayoutParams) q30Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
        ((FrameLayout.LayoutParams) t20Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!q30Var.D0() && !q30Var.o2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = bm.M(179 + i4);
        if (q30Var.m2.size() > 1) {
            M2 += (bm.M(56.0f) * q30Var.m2.size()) + q30Var.r0;
        }
        if (!q30Var.m1 && !q30Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = bm.M(8.0f) + (paddingTop - M2);
            if (!q30Var.D0() && !q30Var.o2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - bm.M(i5 + 329)) {
                if (q30Var.D0() || q30Var.o2) {
                    i6 = 0;
                }
                M = paddingTop - bm.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = bm.M(8.0f);
        }
        if (q30Var.k2) {
            M = 0;
        }
        if (y20Var.getPaddingTop() != M) {
            if (q30Var.m1 && q30Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = y20Var.getPaddingBottom();
            }
            y20Var.setPadding(0, M, 0, paddingBottom);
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
