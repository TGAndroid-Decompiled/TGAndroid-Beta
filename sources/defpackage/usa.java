package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class usa extends FrameLayout implements vxb {
    public rsa[] a;
    public ab7[] b;
    public int[] c;
    public ssa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (bm.R1()) {
            return (bm.M(490.0f) - (bm.M(2.0f) * (i - 1))) / i;
        }
        return (bm.q.x - (bm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        rsa rsaVar = this.a[i];
        FrameLayout frameLayout = rsaVar.f;
        yi2 yi2Var = rsaVar.e;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        AnimatorSet animatorSet = rsaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            rsaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        rsaVar.h = animatorSet2;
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
        rsaVar.h.setDuration(200L);
        rsaVar.h.addListener(new z09(rsaVar, (byte) 23));
        rsaVar.h.start();
    }

    public final void c(int i, int i2, ab7 ab7Var) {
        ab7[] ab7VarArr = this.b;
        ab7VarArr[i] = ab7Var;
        this.c[i] = i2;
        rsa[] rsaVarArr = this.a;
        if (ab7Var != null) {
            rsaVarArr[i].setVisibility(0);
            rsaVarArr[i].setMessageObject(ab7Var);
            return;
        }
        rsaVarArr[i].clearAnimation();
        rsaVarArr[i].setVisibility(4);
        ab7VarArr[i] = null;
    }

    public ssa getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (bm.M(2.0f) * (this.e - 1))) / this.e;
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
                M = bm.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (bm.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (bm.R1()) {
                    layoutParams.width = bm.M(490.0f) - ((bm.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = bm.q.x - ((bm.M(2.0f) + a) * (this.e - 1));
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
            i3 = bm.M(2.0f);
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

    public void setDelegate(ssa ssaVar) {
        this.d = ssaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        rsa[] rsaVarArr = this.a;
        for (int i3 = 0; i3 < rsaVarArr.length; i3++) {
            rsaVarArr[i3].clearAnimation();
            rsa rsaVar = rsaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            rsaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(cyb.v0(null, cyb.ui, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
