package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class eb1 extends AnimatorListenerAdapter {
    public final hb1 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final fb1 h;

    public eb1(fb1 fb1Var, hb1 hb1Var, float f, float f2, float f3, int i, boolean z) {
        this.h = fb1Var;
        this.a = hb1Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        hb1 hb1Var = this.a;
        hb1Var.a = f;
        hb1Var.b = this.c;
        hb1Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fb1 fb1Var = this.h;
        SparseArray sparseArray = fb1Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            fb1Var.x.remove(i);
        }
    }
}
