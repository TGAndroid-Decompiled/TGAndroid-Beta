package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
public final class bpa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public bpa(Object obj, boolean z, byte b) {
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
                ((uqa) obj).E1 = null;
                return;
            case 10:
                o5f o5fVar = (o5f) obj;
                AnimatorSet animatorSet = o5fVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    o5fVar.m1 = null;
                    return;
                }
                return;
            case 11:
                k7f k7fVar = (k7f) obj;
                AnimatorSet animatorSet2 = k7fVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    k7fVar.r1 = null;
                    return;
                }
                return;
            case 13:
                tsf tsfVar = (tsf) obj;
                AnimatorSet animatorSet3 = tsfVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    tsfVar.f = null;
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
                uqa uqaVar = (uqa) obj;
                if (uqaVar.E1 != null) {
                    uqaVar.E1 = null;
                    if (!z) {
                        uqaVar.s0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xqa xqaVar = (xqa) obj;
                ValueAnimator valueAnimator = xqaVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    xqaVar.F0 = f;
                    xqaVar.E0 = null;
                    return;
                }
                return;
            case 2:
                vhb vhbVar = (vhb) obj;
                if (z) {
                    vhbVar.setVisibility(8);
                }
                vhbVar.c = null;
                return;
            case 3:
                xjb xjbVar = (xjb) obj;
                if (!z) {
                    xjbVar.Z0.setVisibility(8);
                }
                xjbVar.j2 = null;
                return;
            case 4:
                qkb qkbVar = (qkb) obj;
                qkbVar.M0.e();
                if (z) {
                    f2 = qkbVar.x.c;
                }
                qkbVar.i0 = f2;
                bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                qkbVar.w.invalidate();
                qkbVar.y1 = null;
                return;
            case 5:
                super.onAnimationEnd(animator);
                bme bmeVar = (bme) obj;
                if (!z) {
                    f = 0.0f;
                }
                bmeVar.Q = f;
                bmeVar.invalidate();
                return;
            case 6:
                ooe ooeVar = (ooe) obj;
                if (!z) {
                    f = 0.0f;
                }
                ooeVar.H = f;
                return;
            case 7:
                nwe nweVar = (nwe) obj;
                long j = nweVar.f;
                if (nweVar.h0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    nweVar.b0 = f;
                    nweVar.m();
                    nweVar.c0 = false;
                    ImageView imageView = nweVar.L;
                    int i2 = 2131231899;
                    if (nweVar.W) {
                        i = 2131231899;
                    } else {
                        i = 2131231896;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = nweVar.K;
                    if (!nweVar.W) {
                        i2 = 2131231897;
                    }
                    imageView2.setImageResource(i2);
                    nweVar.h0 = null;
                    gj7.w1(nweVar.e).d4.edit().putBoolean(ss6.n(j, "topicssidetabs"), nweVar.a0).putBoolean(ss6.n(j, "topicssidetabsb"), nweVar.W).apply();
                    Boolean bool = nweVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = nweVar.g0.booleanValue();
                        nweVar.g0 = null;
                        nweVar.a(booleanValue);
                    }
                    nm.h3(new dwe(this, (byte) 0));
                    return;
                }
                return;
            case 8:
                iwe iweVar = (iwe) obj;
                if (!z) {
                    f = 0.0f;
                }
                iweVar.J = f;
                iweVar.h();
                return;
            case 9:
                mwe mweVar = (mwe) obj;
                if (!z) {
                    f = 0.0f;
                }
                mweVar.b0 = f;
                mweVar.h();
                mweVar.g();
                return;
            case 10:
                o5f o5fVar = (o5f) obj;
                AnimatorSet animatorSet = o5fVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        o5fVar.n1.setVisibility(4);
                    }
                    o5fVar.m1 = null;
                    return;
                }
                return;
            case 11:
                k7f k7fVar = (k7f) obj;
                AnimatorSet animatorSet2 = k7fVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        k7fVar.q1.setVisibility(4);
                    }
                    k7fVar.r1 = null;
                    return;
                }
                return;
            case 12:
                mjf mjfVar = (mjf) obj;
                mjfVar.w = null;
                if (z) {
                    TextView[] textViewArr = mjfVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!mjfVar.K && (drawable = (drawableArr = mjfVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                mjfVar.K = false;
                if (!mjfVar.S) {
                    mjfVar.n = mjfVar.r;
                }
                mjfVar.s = 0.0f;
                mjfVar.invalidate();
                return;
            case 13:
                tsf tsfVar = (tsf) obj;
                AnimatorSet animatorSet3 = tsfVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    tsfVar.f = null;
                    if (!z) {
                        tsfVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                uuf uufVar = (uuf) obj;
                wc wcVar = uufVar.c0;
                if (!uufVar.a0) {
                    wcVar.setVisibility(8);
                    wcVar.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                uufVar.b0 = f;
                wcVar.setAlpha(f);
                uufVar.invalidate();
                if (uufVar.a0) {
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
