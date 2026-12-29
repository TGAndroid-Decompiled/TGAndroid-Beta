package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class anf extends AnimatorListenerAdapter {
    public final byte a;
    public final bnf b;

    public anf(bnf bnfVar, byte b) {
        this.a = b;
        this.b = bnfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bnf bnfVar = this.b;
        switch (b) {
            case 0:
                bnfVar.b.setVisibility(8);
                return;
            default:
                bnfVar.c.setVisibility(8);
                return;
        }
    }
}
