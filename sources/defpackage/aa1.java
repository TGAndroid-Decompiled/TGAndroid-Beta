package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class aa1 extends AnimatorListenerAdapter {
    public final da1 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final ba1 h;

    public aa1(ba1 ba1Var, da1 da1Var, float f, float f2, float f3, int i, boolean z) {
        this.h = ba1Var;
        this.a = da1Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        da1 da1Var = this.a;
        da1Var.a = f;
        da1Var.b = this.c;
        da1Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ba1 ba1Var = this.h;
        SparseArray sparseArray = ba1Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            ba1Var.x.remove(i);
        }
    }
}
