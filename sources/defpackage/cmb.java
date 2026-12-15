package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cmb extends AnimatorListenerAdapter {
    public final byte a;
    public final emb b;

    public cmb(emb embVar, byte b) {
        this.a = b;
        this.b = embVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        emb embVar = this.b;
        switch (b) {
            case 0:
                qmb qmbVar = embVar.j0;
                qmbVar.Y = 0.0f;
                qmbVar.V();
                return;
            default:
                qmb qmbVar2 = embVar.j0;
                qmbVar2.X = 0.0f;
                qmbVar2.a0 = 0.0f;
                qmbVar2.V();
                return;
        }
    }
}
