package defpackage;

import android.animation.ValueAnimator;
public final class slb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tlb b;

    public slb(tlb tlbVar, byte b) {
        this.a = b;
        this.b = tlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tlb tlbVar = this.b;
        switch (b) {
            case 0:
                tlbVar.b(valueAnimator);
                return;
            default:
                tlbVar.getClass();
                tlbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
