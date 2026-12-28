package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jkb extends AnimatorListenerAdapter {
    public final byte a;
    public final zjb b;

    public jkb(zjb zjbVar, byte b) {
        this.a = b;
        this.b = zjbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zjb zjbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                qkb qkbVar = zjbVar.b;
                tm9 tm9Var = qkbVar.x1;
                if (tm9Var != null) {
                    tm9Var.b();
                    qkbVar.w.removeView(qkbVar.x1);
                }
                qkbVar.x1 = null;
                qkbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                tm9 tm9Var2 = zjbVar.b.x1;
                if (tm9Var2 != null) {
                    tm9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
