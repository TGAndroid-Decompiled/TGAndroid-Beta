package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c94 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public c94(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        e94 e94Var = (e94) this.d;
        if (e94Var.h) {
            e94Var.d(this.b + this.c, 1.0f);
            if (e94Var.h) {
                e94Var.h = false;
            }
            e94Var.b.X(e94Var.f, e94Var.a);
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
                vnc vncVar = (vnc) this.d;
                vncVar.P = false;
                vncVar.N = true;
                vncVar.a0 = this.b;
                vncVar.b0 = this.c;
                vncVar.requestLayout();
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
