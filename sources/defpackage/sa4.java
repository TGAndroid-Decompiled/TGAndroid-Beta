package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sa4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public sa4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        ua4 ua4Var = (ua4) this.d;
        if (ua4Var.h) {
            ua4Var.d(this.b + this.c, 1.0f);
            if (ua4Var.h) {
                ua4Var.h = false;
            }
            ua4Var.b.G(ua4Var.f, ua4Var.a);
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
                xpc xpcVar = (xpc) this.d;
                xpcVar.P = false;
                xpcVar.N = true;
                xpcVar.a0 = this.b;
                xpcVar.b0 = this.c;
                xpcVar.requestLayout();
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
