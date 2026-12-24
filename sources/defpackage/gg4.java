package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gg4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public gg4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        ig4 ig4Var = (ig4) this.d;
        if (ig4Var.h) {
            ig4Var.d(this.b + this.c, 1.0f);
            if (ig4Var.h) {
                ig4Var.h = false;
            }
            ig4Var.b.v0(ig4Var.f, ig4Var.a);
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
                z6d z6dVar = (z6d) this.d;
                z6dVar.S = false;
                z6dVar.Q = true;
                z6dVar.d0 = this.b;
                z6dVar.e0 = this.c;
                z6dVar.requestLayout();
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
