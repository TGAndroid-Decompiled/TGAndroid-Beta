package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class m91 extends AnimatorListenerAdapter {
    public final p91 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final n91 h;

    public m91(n91 n91Var, p91 p91Var, float f, float f2, float f3, int i, boolean z) {
        this.h = n91Var;
        this.a = p91Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        p91 p91Var = this.a;
        p91Var.a = f;
        p91Var.b = this.c;
        p91Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        n91 n91Var = this.h;
        SparseArray sparseArray = n91Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            n91Var.x.remove(i);
        }
    }
}
