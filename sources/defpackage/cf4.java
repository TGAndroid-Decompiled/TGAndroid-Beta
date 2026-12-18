package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cf4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public cf4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        ef4 ef4Var = (ef4) this.d;
        if (ef4Var.h) {
            ef4Var.d(this.b + this.c, 1.0f);
            if (ef4Var.h) {
                ef4Var.h = false;
            }
            ef4Var.b.z0(ef4Var.f, ef4Var.a);
        }
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                q4d q4dVar = (q4d) this.d;
                q4dVar.S = false;
                q4dVar.Q = true;
                q4dVar.d0 = this.b;
                q4dVar.e0 = this.c;
                q4dVar.requestLayout();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void b(Animator animator) {
    }
}
