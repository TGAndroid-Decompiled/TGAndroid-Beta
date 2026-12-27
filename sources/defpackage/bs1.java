package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class bs1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final vg0 c;
    public final qx1 d;
    public final i5b e;
    public final boolean f;
    public final fx1 h;
    public final rx1 n;

    public bs1(rx1 rx1Var, boolean z, boolean z2, vg0 vg0Var, qx1 qx1Var, i5b i5bVar, boolean z3, fx1 fx1Var) {
        this.n = rx1Var;
        this.a = z;
        this.b = z2;
        this.c = vg0Var;
        this.d = qx1Var;
        this.e = i5bVar;
        this.f = z3;
        this.h = fx1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        rx1 rx1Var = this.n;
        rx1Var.a3[1] = null;
        rx1Var.U2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.a3;
        if (animator.equals(objArr[1])) {
            vg0 vg0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && vg0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(d93.h);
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
            if (vg0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(vg0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new k01(this, (byte) 9));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
