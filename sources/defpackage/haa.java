package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class haa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public haa(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((zka) obj).n = null;
                return;
            case 2:
                ((qsa) obj).T1 = null;
                return;
            case 12:
                pkc pkcVar = (pkc) obj;
                AnimatorSet animatorSet = pkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pkcVar.j1 = null;
                    return;
                }
                return;
            case 13:
                emc emcVar = (emc) obj;
                AnimatorSet animatorSet2 = emcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    emcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                a6d a6dVar = (a6d) obj;
                AnimatorSet animatorSet3 = a6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    a6dVar.f = null;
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
        fi5 fi5Var;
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
                iaa iaaVar = (iaa) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = iaaVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                iaaVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(iaaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = bm.s(iaaVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                iaaVar.O = null;
                return;
            case 1:
                zka zkaVar = (zka) obj;
                if (zkaVar.n != null && (fi5Var = zkaVar.r) != null) {
                    if (!z) {
                        fi5Var.setVisibility(4);
                    }
                    zkaVar.n = null;
                    return;
                }
                return;
            case 2:
                qsa qsaVar = (qsa) obj;
                if (qsaVar.T1 != null) {
                    qsaVar.T1 = null;
                    if (!z) {
                        qsaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                tsa tsaVar = (tsa) obj;
                ValueAnimator valueAnimator = tsaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    tsaVar.C0 = f;
                    tsaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                qjb qjbVar = (qjb) obj;
                if (z) {
                    qjbVar.setVisibility(8);
                }
                qjbVar.c = null;
                return;
            case 5:
                ulb ulbVar = (ulb) obj;
                if (!z) {
                    ulbVar.W0.setVisibility(8);
                }
                ulbVar.g2 = null;
                return;
            case 6:
                nmb nmbVar = (nmb) obj;
                nmbVar.J0.e();
                if (z) {
                    f2 = nmbVar.x.c;
                }
                nmbVar.f0 = f2;
                ef8 currentPeerView = nmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                nmbVar.w.invalidate();
                nmbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                h1c h1cVar = (h1c) obj;
                if (!z) {
                    f = 0.0f;
                }
                h1cVar.N = f;
                h1cVar.invalidate();
                return;
            case 8:
                s3c s3cVar = (s3c) obj;
                if (!z) {
                    f = 0.0f;
                }
                s3cVar.E = f;
                return;
            case 9:
                rbc rbcVar = (rbc) obj;
                long j = rbcVar.f;
                if (rbcVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    rbcVar.V = f;
                    rbcVar.m();
                    rbcVar.W = false;
                    ImageView imageView = rbcVar.I;
                    int i3 = 2131231894;
                    if (rbcVar.T) {
                        i = 2131231894;
                    } else {
                        i = 2131231891;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = rbcVar.H;
                    if (!rbcVar.T) {
                        i3 = 2131231892;
                    }
                    imageView2.setImageResource(i3);
                    rbcVar.e0 = null;
                    lj7.s1(rbcVar.e).a4.edit().putBoolean(d37.n(j, "topicssidetabs"), rbcVar.U).putBoolean(d37.n(j, "topicssidetabsb"), rbcVar.T).apply();
                    Boolean bool = rbcVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = rbcVar.d0.booleanValue();
                        rbcVar.d0 = null;
                        rbcVar.a(booleanValue);
                    }
                    bm.f3(new cub(this, (byte) 18));
                    return;
                }
                return;
            case 10:
                mbc mbcVar = (mbc) obj;
                if (!z) {
                    f = 0.0f;
                }
                mbcVar.G = f;
                mbcVar.h();
                return;
            case 11:
                qbc qbcVar = (qbc) obj;
                if (!z) {
                    f = 0.0f;
                }
                qbcVar.V = f;
                qbcVar.h();
                qbcVar.g();
                return;
            case 12:
                pkc pkcVar = (pkc) obj;
                AnimatorSet animatorSet = pkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        pkcVar.k1.setVisibility(4);
                    }
                    pkcVar.j1 = null;
                    return;
                }
                return;
            case 13:
                emc emcVar = (emc) obj;
                AnimatorSet animatorSet2 = emcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        emcVar.n1.setVisibility(4);
                    }
                    emcVar.o1 = null;
                    return;
                }
                return;
            case 14:
                twc twcVar = (twc) obj;
                twcVar.w = null;
                if (z) {
                    TextView[] textViewArr = twcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!twcVar.H && (drawable = (drawableArr = twcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                twcVar.H = false;
                if (!twcVar.P) {
                    twcVar.n = twcVar.r;
                }
                twcVar.s = 0.0f;
                twcVar.invalidate();
                return;
            case 15:
                a6d a6dVar = (a6d) obj;
                AnimatorSet animatorSet3 = a6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    a6dVar.f = null;
                    if (!z) {
                        a6dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                e8d e8dVar = (e8d) obj;
                gu0 gu0Var = e8dVar.W;
                if (!e8dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                e8dVar.V = f;
                gu0Var.setAlpha(f);
                e8dVar.invalidate();
                if (e8dVar.U) {
                    gu0Var.requestFocus();
                    bm.H3(gu0Var);
                    return;
                }
                gu0Var.clearFocus();
                bm.w1(gu0Var);
                return;
            default:
                tu tuVar = (tu) obj;
                gu0 gu0Var2 = tuVar.c0;
                if (!tuVar.a0) {
                    gu0Var2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                tuVar.b0 = f;
                gu0Var2.setAlpha(f);
                tuVar.j(tuVar.b0);
                tuVar.S.setTranslationX(bm.M(56.0f) * tuVar.b0);
                tuVar.P.setTranslationX(bm.M(112.0f) * tuVar.b0);
                tuVar.invalidate();
                return;
        }
    }
}
