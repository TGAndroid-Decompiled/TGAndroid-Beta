package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
public final class kua extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public kua(byte b, Object obj, boolean z) {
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
                ((rua) obj).n = null;
                return;
            case 1:
                ((a2b) obj).E1 = null;
                return;
            case 11:
                tvc tvcVar = (tvc) obj;
                AnimatorSet animatorSet = tvcVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    tvcVar.m1 = null;
                    return;
                }
                return;
            case 12:
                rxc rxcVar = (rxc) obj;
                AnimatorSet animatorSet2 = rxcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    rxcVar.r1 = null;
                    return;
                }
                return;
            case 14:
                bjd bjdVar = (bjd) obj;
                AnimatorSet animatorSet3 = bjdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bjdVar.f = null;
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
        io5 io5Var;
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
                rua ruaVar = (rua) obj;
                if (ruaVar.n != null && (io5Var = ruaVar.r) != null) {
                    if (!z) {
                        io5Var.setVisibility(4);
                    }
                    ruaVar.n = null;
                    return;
                }
                return;
            case 1:
                a2b a2bVar = (a2b) obj;
                if (a2bVar.E1 != null) {
                    a2bVar.E1 = null;
                    if (!z) {
                        a2bVar.s0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                d2b d2bVar = (d2b) obj;
                ValueAnimator valueAnimator = d2bVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    d2bVar.F0 = f;
                    d2bVar.E0 = null;
                    return;
                }
                return;
            case 3:
                ptb ptbVar = (ptb) obj;
                if (z) {
                    ptbVar.setVisibility(8);
                }
                ptbVar.c = null;
                return;
            case 4:
                svb svbVar = (svb) obj;
                if (!z) {
                    svbVar.Z0.setVisibility(8);
                }
                svbVar.j2 = null;
                return;
            case 5:
                lwb lwbVar = (lwb) obj;
                lwbVar.M0.e();
                if (z) {
                    f2 = lwbVar.x.c;
                }
                lwbVar.i0 = f2;
                jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                lwbVar.w.invalidate();
                lwbVar.y1 = null;
                return;
            case 6:
                super.onAnimationEnd(animator);
                sbc sbcVar = (sbc) obj;
                if (!z) {
                    f = 0.0f;
                }
                sbcVar.Q = f;
                sbcVar.invalidate();
                return;
            case 7:
                kec kecVar = (kec) obj;
                if (!z) {
                    f = 0.0f;
                }
                kecVar.H = f;
                return;
            case 8:
                imc imcVar = (imc) obj;
                long j = imcVar.f;
                if (imcVar.h0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    imcVar.b0 = f;
                    imcVar.m();
                    imcVar.c0 = false;
                    ImageView imageView = imcVar.L;
                    int i2 = 2131231899;
                    if (imcVar.W) {
                        i = 2131231899;
                    } else {
                        i = 2131231896;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = imcVar.K;
                    if (!imcVar.W) {
                        i2 = 2131231897;
                    }
                    imageView2.setImageResource(i2);
                    imcVar.h0 = null;
                    pq7.v1(imcVar.e).d4.edit().putBoolean(yz6.l(j, "topicssidetabs"), imcVar.a0).putBoolean(yz6.l(j, "topicssidetabsb"), imcVar.W).apply();
                    Boolean bool = imcVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = imcVar.g0.booleanValue();
                        imcVar.g0 = null;
                        imcVar.a(booleanValue);
                    }
                    cn.g3(new vub(this, (byte) 27));
                    return;
                }
                return;
            case 9:
                dmc dmcVar = (dmc) obj;
                if (!z) {
                    f = 0.0f;
                }
                dmcVar.J = f;
                dmcVar.h();
                return;
            case 10:
                hmc hmcVar = (hmc) obj;
                if (!z) {
                    f = 0.0f;
                }
                hmcVar.b0 = f;
                hmcVar.h();
                hmcVar.g();
                return;
            case 11:
                tvc tvcVar = (tvc) obj;
                AnimatorSet animatorSet = tvcVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        tvcVar.n1.setVisibility(4);
                    }
                    tvcVar.m1 = null;
                    return;
                }
                return;
            case 12:
                rxc rxcVar = (rxc) obj;
                AnimatorSet animatorSet2 = rxcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        rxcVar.q1.setVisibility(4);
                    }
                    rxcVar.r1 = null;
                    return;
                }
                return;
            case 13:
                u9d u9dVar = (u9d) obj;
                u9dVar.w = null;
                if (z) {
                    TextView[] textViewArr = u9dVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!u9dVar.K && (drawable = (drawableArr = u9dVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                u9dVar.K = false;
                if (!u9dVar.S) {
                    u9dVar.n = u9dVar.r;
                }
                u9dVar.s = 0.0f;
                u9dVar.invalidate();
                return;
            case 14:
                bjd bjdVar = (bjd) obj;
                AnimatorSet animatorSet3 = bjdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bjdVar.f = null;
                    if (!z) {
                        bjdVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                eld eldVar = (eld) obj;
                ad adVar = eldVar.c0;
                if (!eldVar.a0) {
                    adVar.setVisibility(8);
                    adVar.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                eldVar.b0 = f;
                adVar.setAlpha(f);
                eldVar.invalidate();
                if (eldVar.a0) {
                    adVar.requestFocus();
                    cn.I3(adVar);
                    return;
                }
                adVar.clearFocus();
                cn.x1(adVar);
                return;
            default:
                vv vvVar = (vv) obj;
                ad adVar2 = vvVar.f0;
                if (!vvVar.d0) {
                    adVar2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                vvVar.e0 = f;
                adVar2.setAlpha(f);
                vvVar.j(vvVar.e0);
                vvVar.V.setTranslationX(cn.M(56.0f) * vvVar.e0);
                vvVar.S.setTranslationX(cn.M(112.0f) * vvVar.e0);
                vvVar.invalidate();
                return;
        }
    }
}
