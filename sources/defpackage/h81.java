package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class h81 extends AnimatorListenerAdapter {
    public final k81 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final i81 h;

    public h81(i81 i81Var, k81 k81Var, float f, float f2, float f3, int i, boolean z) {
        this.h = i81Var;
        this.a = k81Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        k81 k81Var = this.a;
        k81Var.a = f;
        k81Var.b = this.c;
        k81Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        i81 i81Var = this.h;
        SparseArray sparseArray = i81Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            i81Var.x.remove(i);
        }
    }
}
