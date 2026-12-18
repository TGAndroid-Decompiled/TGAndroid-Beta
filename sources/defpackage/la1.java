package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class la1 extends AnimatorListenerAdapter {
    public final oa1 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final ma1 h;

    public la1(ma1 ma1Var, oa1 oa1Var, float f, float f2, float f3, int i, boolean z) {
        this.h = ma1Var;
        this.a = oa1Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        oa1 oa1Var = this.a;
        oa1Var.a = f;
        oa1Var.b = this.c;
        oa1Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ma1 ma1Var = this.h;
        SparseArray sparseArray = ma1Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            ma1Var.x.remove(i);
        }
    }
}
