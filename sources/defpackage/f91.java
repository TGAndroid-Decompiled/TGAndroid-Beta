package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class f91 extends AnimatorListenerAdapter {
    public final i91 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final g91 h;

    public f91(g91 g91Var, i91 i91Var, float f, float f2, float f3, int i, boolean z) {
        this.h = g91Var;
        this.a = i91Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        i91 i91Var = this.a;
        i91Var.a = f;
        i91Var.b = this.c;
        i91Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        g91 g91Var = this.h;
        SparseArray sparseArray = g91Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            g91Var.x.remove(i);
        }
    }
}
