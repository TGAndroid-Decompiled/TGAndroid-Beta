package defpackage;

import android.animation.ValueAnimator;
public final class mpc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final npc b;

    public mpc(npc npcVar, byte b) {
        this.a = b;
        this.b = npcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        npc npcVar = this.b;
        switch (b) {
            case 0:
                npcVar.getClass();
                npcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                npcVar.a(npcVar.S, npcVar.T);
                return;
            default:
                npcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                npcVar.invalidate();
                return;
        }
    }
}
