package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class hs1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final yg0 c;
    public final xx1 d;
    public final p5b e;
    public final boolean f;
    public final mx1 h;
    public final yx1 n;

    public hs1(yx1 yx1Var, boolean z, boolean z2, yg0 yg0Var, xx1 xx1Var, p5b p5bVar, boolean z3, mx1 mx1Var) {
        this.n = yx1Var;
        this.a = z;
        this.b = z2;
        this.c = yg0Var;
        this.d = xx1Var;
        this.e = p5bVar;
        this.f = z3;
        this.h = mx1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        yx1 yx1Var = this.n;
        yx1Var.a3[1] = null;
        yx1Var.U2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.a3;
        if (animator.equals(objArr[1])) {
            yg0 yg0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && yg0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(m93.h);
            objArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, View.TRANSLATION_Y, 0.0f));
            }
            if (yg0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(yg0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new q01(this, (byte) 9));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
