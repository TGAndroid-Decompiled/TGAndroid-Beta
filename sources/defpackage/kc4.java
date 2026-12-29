package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kc4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public kc4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        mc4 mc4Var = (mc4) this.d;
        if (mc4Var.h) {
            mc4Var.d(this.b + this.c, 1.0f);
            if (mc4Var.h) {
                mc4Var.h = false;
            }
            mc4Var.b.V(mc4Var.f, mc4Var.a);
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
                skf skfVar = (skf) this.d;
                skfVar.S = false;
                skfVar.Q = true;
                skfVar.d0 = this.b;
                skfVar.e0 = this.c;
                skfVar.requestLayout();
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
