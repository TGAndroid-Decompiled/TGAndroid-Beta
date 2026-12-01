package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class t81 extends AnimatorListenerAdapter {
    public final w81 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final u81 h;

    public t81(u81 u81Var, w81 w81Var, float f, float f2, float f3, int i, boolean z) {
        this.h = u81Var;
        this.a = w81Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        w81 w81Var = this.a;
        w81Var.a = f;
        w81Var.b = this.c;
        w81Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        u81 u81Var = this.h;
        SparseArray sparseArray = u81Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            u81Var.x.remove(i);
        }
    }
}
