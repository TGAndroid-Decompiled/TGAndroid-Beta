package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eg4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public eg4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        gg4 gg4Var = (gg4) this.d;
        if (gg4Var.h) {
            gg4Var.d(this.b + this.c, 1.0f);
            if (gg4Var.h) {
                gg4Var.h = false;
            }
            gg4Var.b.u0(gg4Var.f, gg4Var.a);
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
                o5d o5dVar = (o5d) this.d;
                o5dVar.S = false;
                o5dVar.Q = true;
                o5dVar.d0 = this.b;
                o5dVar.e0 = this.c;
                o5dVar.requestLayout();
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
