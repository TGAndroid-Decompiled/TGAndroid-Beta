package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class ib1 extends AnimatorListenerAdapter {
    public final lb1 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final jb1 h;

    public ib1(jb1 jb1Var, lb1 lb1Var, float f, float f2, float f3, int i, boolean z) {
        this.h = jb1Var;
        this.a = lb1Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        lb1 lb1Var = this.a;
        lb1Var.a = f;
        lb1Var.b = this.c;
        lb1Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jb1 jb1Var = this.h;
        SparseArray sparseArray = jb1Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            jb1Var.x.remove(i);
        }
    }
}
