package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class kb1 extends AnimatorListenerAdapter {
    public final nb1 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final lb1 h;

    public kb1(lb1 lb1Var, nb1 nb1Var, float f, float f2, float f3, int i, boolean z) {
        this.h = lb1Var;
        this.a = nb1Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        nb1 nb1Var = this.a;
        nb1Var.a = f;
        nb1Var.b = this.c;
        nb1Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        lb1 lb1Var = this.h;
        SparseArray sparseArray = lb1Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            lb1Var.x.remove(i);
        }
    }
}
