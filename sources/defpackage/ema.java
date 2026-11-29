package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ema extends FrameLayout implements tqb {
    public bma[] a;
    public s67[] b;
    public int[] c;
    public cma d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (hm.O1()) {
            return (hm.L(490.0f) - (hm.L(2.0f) * (i - 1))) / i;
        }
        return (hm.q.x - (hm.L(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        bma bmaVar = this.a[i];
        FrameLayout frameLayout = bmaVar.f;
        vh2 vh2Var = bmaVar.e;
        if (vh2Var.getVisibility() != 0) {
            vh2Var.setVisibility(0);
        }
        vh2Var.a(z, true);
        AnimatorSet animatorSet = bmaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            bmaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        bmaVar.h = animatorSet2;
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
        bmaVar.h.setDuration(200L);
        bmaVar.h.addListener(new z89(bmaVar, (byte) 16));
        bmaVar.h.start();
    }

    public final void c(int i, int i2, s67 s67Var) {
        s67[] s67VarArr = this.b;
        s67VarArr[i] = s67Var;
        this.c[i] = i2;
        bma[] bmaVarArr = this.a;
        if (s67Var != null) {
            bmaVarArr[i].setVisibility(0);
            bmaVarArr[i].setMessageObject(s67Var);
            return;
        }
        bmaVarArr[i].clearAnimation();
        bmaVarArr[i].setVisibility(4);
        s67VarArr[i] = null;
    }

    public cma getDelegate() {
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
        int L;
        View[] viewArr = this.a;
        if (this.r) {
            a = (View.MeasureSpec.getSize(i) - (hm.L(2.0f) * (this.e - 1))) / this.e;
        } else {
            a = a(this.e);
        }
        this.h = true;
        int i3 = 0;
        for (int i4 = 0; i4 < this.e; i4++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i4].getLayoutParams();
            if (this.f) {
                L = 0;
            } else {
                L = hm.L(2.0f);
            }
            layoutParams.topMargin = L;
            layoutParams.leftMargin = (hm.L(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (hm.O1()) {
                    layoutParams.width = hm.L(490.0f) - ((hm.L(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = hm.q.x - ((hm.L(2.0f) + a) * (this.e - 1));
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
            i3 = hm.L(2.0f);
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

    public void setDelegate(cma cmaVar) {
        this.d = cmaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        bma[] bmaVarArr = this.a;
        for (int i3 = 0; i3 < bmaVarArr.length; i3++) {
            bmaVarArr[i3].clearAnimation();
            bma bmaVar = bmaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            bmaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(brb.w0(null, brb.Ci, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
