package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
public final class uqa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public uqa(Object obj, boolean z, byte b) {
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
                ((nsa) obj).E1 = null;
                return;
            case 10:
                g9f g9fVar = (g9f) obj;
                AnimatorSet animatorSet = g9fVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g9fVar.m1 = null;
                    return;
                }
                return;
            case 11:
                cbf cbfVar = (cbf) obj;
                AnimatorSet animatorSet2 = cbfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    cbfVar.r1 = null;
                    return;
                }
                return;
            case 13:
                nwf nwfVar = (nwf) obj;
                AnimatorSet animatorSet3 = nwfVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    nwfVar.f = null;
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
                nsa nsaVar = (nsa) obj;
                if (nsaVar.E1 != null) {
                    nsaVar.E1 = null;
                    if (!z) {
                        nsaVar.s0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                qsa qsaVar = (qsa) obj;
                ValueAnimator valueAnimator = qsaVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    qsaVar.F0 = f;
                    qsaVar.E0 = null;
                    return;
                }
                return;
            case 2:
                qjb qjbVar = (qjb) obj;
                if (z) {
                    qjbVar.setVisibility(8);
                }
                qjbVar.c = null;
                return;
            case 3:
                rlb rlbVar = (rlb) obj;
                if (!z) {
                    rlbVar.Z0.setVisibility(8);
                }
                rlbVar.j2 = null;
                return;
            case 4:
                lmb lmbVar = (lmb) obj;
                lmbVar.M0.e();
                if (z) {
                    f2 = lmbVar.x.c;
                }
                lmbVar.i0 = f2;
                tg8 currentPeerView = lmbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                lmbVar.w.invalidate();
                lmbVar.y1 = null;
                return;
            case 5:
                super.onAnimationEnd(animator);
                zoe zoeVar = (zoe) obj;
                if (!z) {
                    f = 0.0f;
                }
                zoeVar.Q = f;
                zoeVar.invalidate();
                return;
            case 6:
                pre preVar = (pre) obj;
                if (!z) {
                    f = 0.0f;
                }
                preVar.H = f;
                return;
            case 7:
                rze rzeVar = (rze) obj;
                long j = rzeVar.f;
                if (rzeVar.h0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    rzeVar.b0 = f;
                    rzeVar.m();
                    rzeVar.c0 = false;
                    ImageView imageView = rzeVar.L;
                    int i2 = 2131231899;
                    if (rzeVar.W) {
                        i = 2131231899;
                    } else {
                        i = 2131231896;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = rzeVar.K;
                    if (!rzeVar.W) {
                        i2 = 2131231897;
                    }
                    imageView2.setImageResource(i2);
                    rzeVar.h0 = null;
                    mk7.w1(rzeVar.e).d4.edit().putBoolean(zt6.n(j, "topicssidetabs"), rzeVar.a0).putBoolean(zt6.n(j, "topicssidetabsb"), rzeVar.W).apply();
                    Boolean bool = rzeVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = rzeVar.g0.booleanValue();
                        rzeVar.g0 = null;
                        rzeVar.a(booleanValue);
                    }
                    nm.h3(new axe(this, (byte) 2));
                    return;
                }
                return;
            case 8:
                mze mzeVar = (mze) obj;
                if (!z) {
                    f = 0.0f;
                }
                mzeVar.J = f;
                mzeVar.h();
                return;
            case 9:
                qze qzeVar = (qze) obj;
                if (!z) {
                    f = 0.0f;
                }
                qzeVar.b0 = f;
                qzeVar.h();
                qzeVar.g();
                return;
            case 10:
                g9f g9fVar = (g9f) obj;
                AnimatorSet animatorSet = g9fVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        g9fVar.n1.setVisibility(4);
                    }
                    g9fVar.m1 = null;
                    return;
                }
                return;
            case 11:
                cbf cbfVar = (cbf) obj;
                AnimatorSet animatorSet2 = cbfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        cbfVar.q1.setVisibility(4);
                    }
                    cbfVar.r1 = null;
                    return;
                }
                return;
            case 12:
                hnf hnfVar = (hnf) obj;
                hnfVar.w = null;
                if (z) {
                    TextView[] textViewArr = hnfVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!hnfVar.K && (drawable = (drawableArr = hnfVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                hnfVar.K = false;
                if (!hnfVar.S) {
                    hnfVar.n = hnfVar.r;
                }
                hnfVar.s = 0.0f;
                hnfVar.invalidate();
                return;
            case 13:
                nwf nwfVar = (nwf) obj;
                AnimatorSet animatorSet3 = nwfVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    nwfVar.f = null;
                    if (!z) {
                        nwfVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ryf ryfVar = (ryf) obj;
                wc wcVar = ryfVar.c0;
                if (!ryfVar.a0) {
                    wcVar.setVisibility(8);
                    wcVar.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                ryfVar.b0 = f;
                wcVar.setAlpha(f);
                ryfVar.invalidate();
                if (ryfVar.a0) {
                    wcVar.requestFocus();
                    nm.J3(wcVar);
                    return;
                }
                wcVar.clearFocus();
                nm.x1(wcVar);
                return;
            default:
                fv fvVar = (fv) obj;
                wc wcVar2 = fvVar.f0;
                if (!fvVar.d0) {
                    wcVar2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                fvVar.e0 = f;
                wcVar2.setAlpha(f);
                fvVar.j(fvVar.e0);
                fvVar.V.setTranslationX(nm.M(56.0f) * fvVar.e0);
                fvVar.S.setTranslationX(nm.M(112.0f) * fvVar.e0);
                fvVar.invalidate();
                return;
        }
    }
}
