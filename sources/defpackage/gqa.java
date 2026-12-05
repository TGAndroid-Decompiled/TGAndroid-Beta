package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class gqa extends FrameLayout implements evb {
    public cqa[] a;
    public e97[] b;
    public int[] c;
    public dqa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (pl.Q1()) {
            return (pl.M(490.0f) - (pl.M(2.0f) * (i - 1))) / i;
        }
        return (pl.q.x - (pl.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        cqa cqaVar = this.a[i];
        FrameLayout frameLayout = cqaVar.f;
        di2 di2Var = cqaVar.e;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, true);
        AnimatorSet animatorSet = cqaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            cqaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        cqaVar.h = animatorSet2;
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
        cqaVar.h.setDuration(200L);
        cqaVar.h.addListener(new x49(cqaVar, (byte) 20));
        cqaVar.h.start();
    }

    public final void c(int i, int i2, e97 e97Var) {
        e97[] e97VarArr = this.b;
        e97VarArr[i] = e97Var;
        this.c[i] = i2;
        cqa[] cqaVarArr = this.a;
        if (e97Var != null) {
            cqaVarArr[i].setVisibility(0);
            cqaVarArr[i].setMessageObject(e97Var);
            return;
        }
        cqaVarArr[i].clearAnimation();
        cqaVarArr[i].setVisibility(4);
        e97VarArr[i] = null;
    }

    public dqa getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (pl.M(2.0f) * (this.e - 1))) / this.e;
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
                M = pl.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (pl.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (pl.Q1()) {
                    layoutParams.width = pl.M(490.0f) - ((pl.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = pl.q.x - ((pl.M(2.0f) + a) * (this.e - 1));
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
            i3 = pl.M(2.0f);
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

    public void setDelegate(dqa dqaVar) {
        this.d = dqaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        cqa[] cqaVarArr = this.a;
        for (int i3 = 0; i3 < cqaVarArr.length; i3++) {
            cqaVarArr[i3].clearAnimation();
            cqa cqaVar = cqaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            cqaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(lvb.w0(null, lvb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
