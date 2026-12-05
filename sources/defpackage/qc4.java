package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class qc4 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public qc4(Object obj, int i, Object obj2, byte b) {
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
                xc4 xc4Var = (xc4) obj2;
                xc4Var.H = i;
                xc4Var.I = 0.0f;
                ((zx3) obj).run();
                for (int i2 = 0; i2 < xc4Var.getChildCount(); i2++) {
                    xc4Var.getChildAt(i2).setAlpha(0.0f);
                    xc4Var.getChildAt(i2).setTranslationY(pl.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xc4Var.K = ofFloat;
                ofFloat.addUpdateListener(new zb4(this, (byte) 2));
                ofFloat.addListener(new ei2(this, (byte) 24));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                return;
            default:
                xp xpVar = (xp) obj2;
                ((td9) xpVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                xpVar.c = null;
                return;
        }
    }
}
