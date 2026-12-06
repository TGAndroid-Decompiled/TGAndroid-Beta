package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class uc4 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public uc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        int i = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                bd4 bd4Var = (bd4) obj2;
                bd4Var.H = i;
                bd4Var.I = 0.0f;
                ((dy3) obj).run();
                for (int i2 = 0; i2 < bd4Var.getChildCount(); i2++) {
                    bd4Var.getChildAt(i2).setAlpha(0.0f);
                    bd4Var.getChildAt(i2).setTranslationY(ul.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                bd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new dc4(this, (byte) 2));
                ofFloat.addListener(new ji2(this, (byte) 24));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(n63.h);
                ofFloat.start();
                return;
            default:
                cq cqVar = (cq) obj2;
                ((ce9) cqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                cqVar.c = null;
                return;
        }
    }
}
