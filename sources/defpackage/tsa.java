package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
public final class tsa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public tsa(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ata) obj).n = null;
                return;
            case 1:
                ((m0b) obj).C1 = null;
                return;
            case 11:
                ltc ltcVar = (ltc) obj;
                AnimatorSet animatorSet = ltcVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ltcVar.m1 = null;
                    return;
                }
                return;
            case 12:
                fvc fvcVar = (fvc) obj;
                AnimatorSet animatorSet2 = fvcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    fvcVar.r1 = null;
                    return;
                }
                return;
            case 14:
                mgd mgdVar = (mgd) obj;
                AnimatorSet animatorSet3 = mgdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    mgdVar.f = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bn5 bn5Var;
        int i;
        Drawable[] drawableArr;
        Drawable drawable;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ata ataVar = (ata) obj;
                if (ataVar.n != null && (bn5Var = ataVar.r) != null) {
                    if (!z) {
                        bn5Var.setVisibility(4);
                    }
                    ataVar.n = null;
                    return;
                }
                return;
            case 1:
                m0b m0bVar = (m0b) obj;
                if (m0bVar.C1 != null) {
                    m0bVar.C1 = null;
                    if (!z) {
                        m0bVar.s0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                p0b p0bVar = (p0b) obj;
                ValueAnimator valueAnimator = p0bVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    p0bVar.F0 = f;
                    p0bVar.E0 = null;
                    return;
                }
                return;
            case 3:
                nrb nrbVar = (nrb) obj;
                if (z) {
                    nrbVar.setVisibility(8);
                }
                nrbVar.c = null;
                return;
            case 4:
                qtb qtbVar = (qtb) obj;
                if (!z) {
                    qtbVar.Z0.setVisibility(8);
                }
                qtbVar.j2 = null;
                return;
            case 5:
                kub kubVar = (kub) obj;
                kubVar.M0.e();
                if (z) {
                    f2 = kubVar.x.c;
                }
                kubVar.i0 = f2;
                xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                kubVar.w.invalidate();
                kubVar.y1 = null;
                return;
            case 6:
                super.onAnimationEnd(animator);
                q9c q9cVar = (q9c) obj;
                if (!z) {
                    f = 0.0f;
                }
                q9cVar.Q = f;
                q9cVar.invalidate();
                return;
            case 7:
                ecc eccVar = (ecc) obj;
                if (!z) {
                    f = 0.0f;
                }
                eccVar.H = f;
                return;
            case 8:
                ekc ekcVar = (ekc) obj;
                long j = ekcVar.f;
                if (ekcVar.h0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    ekcVar.b0 = f;
                    ekcVar.m();
                    ekcVar.c0 = false;
                    ImageView imageView = ekcVar.L;
                    int i2 = 2131231898;
                    if (ekcVar.W) {
                        i = 2131231898;
                    } else {
                        i = 2131231895;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = ekcVar.K;
                    if (!ekcVar.W) {
                        i2 = 2131231896;
                    }
                    imageView2.setImageResource(i2);
                    ekcVar.h0 = null;
                    ep7.s1(ekcVar.e).d4.edit().putBoolean(ny6.l(j, "topicssidetabs"), ekcVar.a0).putBoolean(ny6.l(j, "topicssidetabsb"), ekcVar.W).apply();
                    Boolean bool = ekcVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = ekcVar.g0.booleanValue();
                        ekcVar.g0 = null;
                        ekcVar.a(booleanValue);
                    }
                    cm.f3(new stb(this, (byte) 24));
                    return;
                }
                return;
            case 9:
                zjc zjcVar = (zjc) obj;
                if (!z) {
                    f = 0.0f;
                }
                zjcVar.J = f;
                zjcVar.h();
                return;
            case 10:
                dkc dkcVar = (dkc) obj;
                if (!z) {
                    f = 0.0f;
                }
                dkcVar.b0 = f;
                dkcVar.h();
                dkcVar.g();
                return;
            case 11:
                ltc ltcVar = (ltc) obj;
                AnimatorSet animatorSet = ltcVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        ltcVar.n1.setVisibility(4);
                    }
                    ltcVar.m1 = null;
                    return;
                }
                return;
            case 12:
                fvc fvcVar = (fvc) obj;
                AnimatorSet animatorSet2 = fvcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        fvcVar.q1.setVisibility(4);
                    }
                    fvcVar.r1 = null;
                    return;
                }
                return;
            case 13:
                h7d h7dVar = (h7d) obj;
                h7dVar.w = null;
                if (z) {
                    TextView[] textViewArr = h7dVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!h7dVar.K && (drawable = (drawableArr = h7dVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                h7dVar.K = false;
                if (!h7dVar.S) {
                    h7dVar.n = h7dVar.r;
                }
                h7dVar.s = 0.0f;
                h7dVar.invalidate();
                return;
            case 14:
                mgd mgdVar = (mgd) obj;
                AnimatorSet animatorSet3 = mgdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    mgdVar.f = null;
                    if (!z) {
                        mgdVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                pid pidVar = (pid) obj;
                uu0 uu0Var = pidVar.c0;
                if (!pidVar.a0) {
                    uu0Var.setVisibility(8);
                    uu0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                pidVar.b0 = f;
                uu0Var.setAlpha(f);
                pidVar.invalidate();
                if (pidVar.a0) {
                    uu0Var.requestFocus();
                    cm.H3(uu0Var);
                    return;
                }
                uu0Var.clearFocus();
                cm.w1(uu0Var);
                return;
            default:
                vu vuVar = (vu) obj;
                uu0 uu0Var2 = vuVar.f0;
                if (!vuVar.d0) {
                    uu0Var2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                vuVar.e0 = f;
                uu0Var2.setAlpha(f);
                vuVar.j(vuVar.e0);
                vuVar.V.setTranslationX(cm.M(56.0f) * vuVar.e0);
                vuVar.S.setTranslationX(cm.M(112.0f) * vuVar.e0);
                vuVar.invalidate();
                return;
        }
    }
}
