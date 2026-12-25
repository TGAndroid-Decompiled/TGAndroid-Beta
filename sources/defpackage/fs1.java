package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class fs1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final yg0 c;
    public final vx1 d;
    public final q4b e;
    public final boolean f;
    public final kx1 h;
    public final wx1 n;

    public fs1(wx1 wx1Var, boolean z, boolean z2, yg0 yg0Var, vx1 vx1Var, q4b q4bVar, boolean z3, kx1 kx1Var) {
        this.n = wx1Var;
        this.a = z;
        this.b = z2;
        this.c = yg0Var;
        this.d = vx1Var;
        this.e = q4bVar;
        this.f = z3;
        this.h = kx1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        wx1 wx1Var = this.n;
        wx1Var.a3[1] = null;
        wx1Var.U2[1].setTranslationY(0.0f);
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
            objArr[1].setInterpolator(k93.h);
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
            objArr[1].addListener(new p01(this, (byte) 9));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
