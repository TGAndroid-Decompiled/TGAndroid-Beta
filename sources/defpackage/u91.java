package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class u91 extends AnimatorListenerAdapter {
    public final x91 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final v91 h;

    public u91(v91 v91Var, x91 x91Var, float f, float f2, float f3, int i, boolean z) {
        this.h = v91Var;
        this.a = x91Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        x91 x91Var = this.a;
        x91Var.a = f;
        x91Var.b = this.c;
        x91Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        v91 v91Var = this.h;
        SparseArray sparseArray = v91Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            v91Var.x.remove(i);
        }
    }
}
