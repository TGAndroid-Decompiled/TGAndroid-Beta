package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class g20 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final s20 e;

    public g20(s20 s20Var, Activity activity) {
        super(activity);
        this.e = s20Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new fy(this, (byte) 1));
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
        s20 s20Var = this.e;
        a20 a20Var = s20Var.n1;
        h20 h20Var = s20Var.i1;
        boolean z = s20Var.j2;
        if (s20Var.m2.size() <= 1) {
            s20Var.q0.setBounds(0, (getMeasuredHeight() - s20Var.t1.getMeasuredHeight()) - s20Var.r0, getMeasuredWidth(), getMeasuredHeight());
            s20Var.q0.draw(canvas);
            if (z) {
                h20Var.setVisibility(8);
            }
        } else if (a20Var.getVisibility() == 0) {
            int M = gl.M(13.0f);
            int translationY = (int) (a20Var.getTranslationY() + ((s20Var.p2 - s20Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + gl.M(10.0f);
            }
            int M2 = gl.M(20.0f) + translationY;
            int M3 = gl.M(15.0f) + getMeasuredHeight();
            int i = s20Var.r0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = gl.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - s20Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * gl.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            s20Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            s20Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                zsb.s0.setColor(zsb.v0(zsb.h5, s20Var.H0));
                f4 = 4.0f;
                rectF.set(s20Var.s0, s20Var.r0 + i4, getMeasuredWidth() - s20Var.s0, gl.M(24.0f) + s20Var.r0 + i4);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f2, gl.M(12.0f) * f2, zsb.s0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = gl.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, gl.M(f4) + i5);
                int v0 = zsb.v0(zsb.zj, s20Var.H0);
                int alpha = Color.alpha(v0);
                zsb.s0.setColor(v0);
                zsb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), zsb.s0);
            }
            if (z) {
                h20Var.setVisibility(0);
                int i6 = (i4 - gl.m) - s20Var.r0;
                float max = Math.max(0.0f, nf4.A(1.0f, s20Var.G2, gl.M(6.0f), gl.M(f3) + i6) - h20Var.getTop());
                h20Var.setTranslationY(max);
                s20Var.j1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g20.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        s20 s20Var = this.e;
        s20Var.P0();
        s20Var.O0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        s20 s20Var = this.e;
        v10 v10Var = s20Var.t1;
        v10 v10Var2 = s20Var.X1;
        a20 a20Var = s20Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (v10Var2.getTag() != null) {
                s20Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!s20Var.l1 && !s20Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        v10Var.setVisibility(i3);
        s20Var.k1.setVisibility(v10Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) a20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + gl.m;
        ((FrameLayout.LayoutParams) s20Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + gl.m;
        ((FrameLayout.LayoutParams) v10Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!s20Var.D0() && !s20Var.o2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = gl.M(179 + i4);
        if (s20Var.m2.size() > 1) {
            M2 += (gl.M(56.0f) * s20Var.m2.size()) + s20Var.r0;
        }
        if (!s20Var.m1 && !s20Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = gl.M(8.0f) + (paddingTop - M2);
            if (!s20Var.D0() && !s20Var.o2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - gl.M(i5 + 329)) {
                if (s20Var.D0() || s20Var.o2) {
                    i6 = 0;
                }
                M = paddingTop - gl.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = gl.M(8.0f);
        }
        if (s20Var.k2) {
            M = 0;
        }
        if (a20Var.getPaddingTop() != M) {
            if (s20Var.m1 && s20Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = a20Var.getPaddingBottom();
            }
            a20Var.setPadding(0, M, 0, paddingBottom);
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
