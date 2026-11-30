package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s46 extends AnimatorListenerAdapter {
    public final byte a;
    public final t46 b;
    public final u46 c;

    public s46(u46 u46Var, t46 t46Var, byte b) {
        this.a = b;
        this.c = u46Var;
        this.b = t46Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u46 u46Var = this.c;
        t46 t46Var = this.b;
        switch (b) {
            case 0:
                t46Var.f = null;
                u46Var.a();
                return;
            default:
                t46Var.f = null;
                u46Var.a();
                return;
        }
    }
}
