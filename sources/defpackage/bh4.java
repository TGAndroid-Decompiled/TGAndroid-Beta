package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class bh4 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public bh4(Object obj, int i, Object obj2, byte b) {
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
                ih4 ih4Var = (ih4) obj2;
                ih4Var.K = i;
                ih4Var.L = 0.0f;
                ((b24) obj).run();
                for (int i2 = 0; i2 < ih4Var.getChildCount(); i2++) {
                    ih4Var.getChildAt(i2).setAlpha(0.0f);
                    ih4Var.getChildAt(i2).setTranslationY(cm.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ih4Var.N = ofFloat;
                ofFloat.addUpdateListener(new kg4(this, (byte) 2));
                ofFloat.addListener(new bk2(this, (byte) 25));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(i83.h);
                ofFloat.start();
                return;
            default:
                lq lqVar = (lq) obj2;
                ((bn9) lqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                lqVar.c = null;
                return;
        }
    }
}
