package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class tqa extends FrameLayout implements kvb {
    public pqa[] a;
    public k97[] b;
    public int[] c;
    public qqa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (ul.Q1()) {
            return (ul.M(490.0f) - (ul.M(2.0f) * (i - 1))) / i;
        }
        return (ul.q.x - (ul.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        pqa pqaVar = this.a[i];
        FrameLayout frameLayout = pqaVar.f;
        ii2 ii2Var = pqaVar.e;
        if (ii2Var.getVisibility() != 0) {
            ii2Var.setVisibility(0);
        }
        ii2Var.a(z, true);
        AnimatorSet animatorSet = pqaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            pqaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        pqaVar.h = animatorSet2;
        float f2 = 0.81f;
        if (z) {
            f = 0.81f;
        } else {
            f = 1.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(frameLayout, View.SCALE_X, f);
        if (!z) {
            f2 = 1.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(frameLayout, View.SCALE_Y, f2));
        pqaVar.h.setDuration(200L);
        pqaVar.h.addListener(new g59(pqaVar, (byte) 20));
        pqaVar.h.start();
    }

    public final void c(int i, int i2, k97 k97Var) {
        k97[] k97VarArr = this.b;
        k97VarArr[i] = k97Var;
        this.c[i] = i2;
        pqa[] pqaVarArr = this.a;
        if (k97Var != null) {
            pqaVarArr[i].setVisibility(0);
            pqaVarArr[i].setMessageObject(k97Var);
            return;
        }
        pqaVarArr[i].clearAnimation();
        pqaVarArr[i].setVisibility(4);
        k97VarArr[i] = null;
    }

    public qqa getDelegate() {
        return this.d;
    }

    @Override
    public final void invalidate() {
        for (int i = 0; i < 6; i++) {
            this.a[i].invalidate();
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int a;
        int M;
        View[] viewArr = this.a;
        if (this.r) {
            a = (View.MeasureSpec.getSize(i) - (ul.M(2.0f) * (this.e - 1))) / this.e;
        } else {
            a = a(this.e);
        }
        this.h = true;
        int i3 = 0;
        for (int i4 = 0; i4 < this.e; i4++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i4].getLayoutParams();
            if (this.f) {
                M = 0;
            } else {
                M = ul.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (ul.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (ul.Q1()) {
                    layoutParams.width = ul.M(490.0f) - ((ul.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = ul.q.x - ((ul.M(2.0f) + a) * (this.e - 1));
                }
            } else {
                layoutParams.width = a;
            }
            layoutParams.height = a;
            layoutParams.gravity = 51;
            viewArr[i4].setLayoutParams(layoutParams);
        }
        this.h = false;
        if (!this.f) {
            i3 = ul.M(2.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + a, 1073741824));
    }

    @Override
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(qqa qqaVar) {
        this.d = qqaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        pqa[] pqaVarArr = this.a;
        for (int i3 = 0; i3 < pqaVarArr.length; i3++) {
            pqaVarArr[i3].clearAnimation();
            pqa pqaVar = pqaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            pqaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(svb.x0(null, svb.Ai, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
