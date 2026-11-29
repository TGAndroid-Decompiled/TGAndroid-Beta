package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class dq1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final df0 c;
    public final yv1 d;
    public final yoa e;
    public final boolean f;
    public final nv1 h;
    public final zv1 n;

    public dq1(zv1 zv1Var, boolean z, boolean z2, df0 df0Var, yv1 yv1Var, yoa yoaVar, boolean z3, nv1 nv1Var) {
        this.n = zv1Var;
        this.a = z;
        this.b = z2;
        this.c = df0Var;
        this.d = yv1Var;
        this.e = yoaVar;
        this.f = z3;
        this.h = nv1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        zv1 zv1Var = this.n;
        zv1Var.W2[1] = null;
        zv1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.W2;
        if (animator.equals(objArr[1])) {
            df0 df0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && df0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(r53.h);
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
            if (df0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(df0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new c91(this, (byte) 7));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
