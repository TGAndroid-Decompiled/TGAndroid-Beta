package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eia extends AnimatorListenerAdapter {
    public final byte a;
    public final gia b;

    public eia(gia giaVar, byte b) {
        this.a = b;
        this.b = giaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gia giaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                giaVar.K = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                giaVar.K = null;
                return;
            default:
                super.onAnimationEnd(animator);
                giaVar.P = 0.0f;
                giaVar.K = null;
                giaVar.O = false;
                giaVar.d(true, false);
                return;
        }
    }
}
