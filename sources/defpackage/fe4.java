package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class fe4 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public fe4(Object obj, int i, Object obj2, byte b) {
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
                me4 me4Var = (me4) obj2;
                me4Var.K = i;
                me4Var.L = 0.0f;
                ((wy3) obj).run();
                for (int i2 = 0; i2 < me4Var.getChildCount(); i2++) {
                    me4Var.getChildAt(i2).setAlpha(0.0f);
                    me4Var.getChildAt(i2).setTranslationY(nm.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                me4Var.N = ofFloat;
                ofFloat.addUpdateListener(new nd4(this, (byte) 3));
                ofFloat.addListener(new ch2(this, (byte) 28));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(h63.h);
                ofFloat.start();
                return;
            default:
                wq wqVar = (wq) obj2;
                ((kf9) wqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                wqVar.c = null;
                return;
        }
    }
}
