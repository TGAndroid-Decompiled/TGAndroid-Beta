package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class r91 extends AnimatorListenerAdapter {
    public final u91 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final s91 h;

    public r91(s91 s91Var, u91 u91Var, float f, float f2, float f3, int i, boolean z) {
        this.h = s91Var;
        this.a = u91Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        u91 u91Var = this.a;
        u91Var.a = f;
        u91Var.b = this.c;
        u91Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        s91 s91Var = this.h;
        SparseArray sparseArray = s91Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            s91Var.x.remove(i);
        }
    }
}
