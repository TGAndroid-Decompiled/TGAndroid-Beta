package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class od4 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public od4(Object obj, int i, Object obj2, byte b) {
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
                vd4 vd4Var = (vd4) obj2;
                vd4Var.H = i;
                vd4Var.I = 0.0f;
                ((wy3) obj).run();
                for (int i2 = 0; i2 < vd4Var.getChildCount(); i2++) {
                    vd4Var.getChildAt(i2).setAlpha(0.0f);
                    vd4Var.getChildAt(i2).setTranslationY(bm.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                vd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new nd4(this, (byte) 1));
                ofFloat.addListener(new zi2(this, (byte) 24));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                return;
            default:
                kq kqVar = (kq) obj2;
                ((gg9) kqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                kqVar.c = null;
                return;
        }
    }
}
