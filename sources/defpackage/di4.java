package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class di4 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public di4(Object obj, int i, Object obj2, byte b) {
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
                ki4 ki4Var = (ki4) obj2;
                ki4Var.K = i;
                ki4Var.L = 0.0f;
                ((b24) obj).run();
                for (int i2 = 0; i2 < ki4Var.getChildCount(); i2++) {
                    ki4Var.getChildAt(i2).setAlpha(0.0f);
                    ki4Var.getChildAt(i2).setTranslationY(cn.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ki4Var.N = ofFloat;
                ofFloat.addUpdateListener(new lh4(this, (byte) 3));
                ofFloat.addListener(new xi2(this, (byte) 27));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(k93.h);
                ofFloat.start();
                return;
            default:
                lr lrVar = (lr) obj2;
                ((un9) lrVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                lrVar.c = null;
                return;
        }
    }
}
