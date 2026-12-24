package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mb4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public mb4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        ob4 ob4Var = (ob4) this.d;
        if (ob4Var.h) {
            ob4Var.d(this.b + this.c, 1.0f);
            if (ob4Var.h) {
                ob4Var.h = false;
            }
            ob4Var.b.o0(ob4Var.f, ob4Var.a);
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
                oxc oxcVar = (oxc) this.d;
                oxcVar.P = false;
                oxcVar.N = true;
                oxcVar.a0 = this.b;
                oxcVar.b0 = this.c;
                oxcVar.requestLayout();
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
