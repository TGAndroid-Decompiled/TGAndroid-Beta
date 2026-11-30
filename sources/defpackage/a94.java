package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a94 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public a94(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        c94 c94Var = (c94) this.d;
        if (c94Var.h) {
            c94Var.d(this.b + this.c, 1.0f);
            if (c94Var.h) {
                c94Var.h = false;
            }
            c94Var.b.v0(c94Var.f, c94Var.a);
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
                mmc mmcVar = (mmc) this.d;
                mmcVar.P = false;
                mmcVar.N = true;
                mmcVar.a0 = this.b;
                mmcVar.b0 = this.c;
                mmcVar.requestLayout();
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
