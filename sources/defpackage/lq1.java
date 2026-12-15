package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class lq1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final mf0 c;
    public final fw1 d;
    public final yva e;
    public final boolean f;
    public final uv1 h;
    public final gw1 n;

    public lq1(gw1 gw1Var, boolean z, boolean z2, mf0 mf0Var, fw1 fw1Var, yva yvaVar, boolean z3, uv1 uv1Var) {
        this.n = gw1Var;
        this.a = z;
        this.b = z2;
        this.c = mf0Var;
        this.d = fw1Var;
        this.e = yvaVar;
        this.f = z3;
        this.h = uv1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        gw1 gw1Var = this.n;
        gw1Var.W2[1] = null;
        gw1Var.Q2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.W2;
        if (animator.equals(objArr[1])) {
            mf0 mf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && mf0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(f73.h);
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
            if (mf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(mf0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new o91(this, (byte) 7));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}
