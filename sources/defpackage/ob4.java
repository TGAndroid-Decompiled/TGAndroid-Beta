package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ob4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public ob4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        qb4 qb4Var = (qb4) this.d;
        if (qb4Var.h) {
            qb4Var.d(this.b + this.c, 1.0f);
            if (qb4Var.h) {
                qb4Var.h = false;
            }
            qb4Var.b.E(qb4Var.f, qb4Var.a);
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
                euc eucVar = (euc) this.d;
                eucVar.P = false;
                eucVar.N = true;
                eucVar.a0 = this.b;
                eucVar.b0 = this.c;
                eucVar.requestLayout();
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
