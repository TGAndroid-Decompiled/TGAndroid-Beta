package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class i91 extends AnimatorListenerAdapter {
    public final l91 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final j91 h;

    public i91(j91 j91Var, l91 l91Var, float f, float f2, float f3, int i, boolean z) {
        this.h = j91Var;
        this.a = l91Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        l91 l91Var = this.a;
        l91Var.a = f;
        l91Var.b = this.c;
        l91Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        j91 j91Var = this.h;
        SparseArray sparseArray = j91Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            j91Var.x.remove(i);
        }
    }
}
