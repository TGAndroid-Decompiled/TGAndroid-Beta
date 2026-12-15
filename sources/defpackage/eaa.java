package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class eaa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public eaa(byte b, Object obj, boolean z) {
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
                ((wka) obj).n = null;
                return;
            case 2:
                ((nsa) obj).T1 = null;
                return;
            case 12:
                ikc ikcVar = (ikc) obj;
                AnimatorSet animatorSet = ikcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ikcVar.j1 = null;
                    return;
                }
                return;
            case 13:
                xlc xlcVar = (xlc) obj;
                AnimatorSet animatorSet2 = xlcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    xlcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                q5d q5dVar = (q5d) obj;
                AnimatorSet animatorSet3 = q5dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q5dVar.f = null;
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
        di5 di5Var;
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
                faa faaVar = (faa) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = faaVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                faaVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(faaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = bm.s(faaVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                faaVar.O = null;
                return;
            case 1:
                wka wkaVar = (wka) obj;
                if (wkaVar.n != null && (di5Var = wkaVar.r) != null) {
                    if (!z) {
                        di5Var.setVisibility(4);
                    }
                    wkaVar.n = null;
                    return;
                }
                return;
            case 2:
                nsa nsaVar = (nsa) obj;
                if (nsaVar.T1 != null) {
                    nsaVar.T1 = null;
                    if (!z) {
                        nsaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                qsa qsaVar = (qsa) obj;
                ValueAnimator valueAnimator = qsaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    qsaVar.C0 = f;
                    qsaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                jjb jjbVar = (jjb) obj;
                if (z) {
                    jjbVar.setVisibility(8);
                }
                jjbVar.c = null;
                return;
            case 5:
                nlb nlbVar = (nlb) obj;
                if (!z) {
                    nlbVar.W0.setVisibility(8);
                }
                nlbVar.g2 = null;
                return;
            case 6:
                gmb gmbVar = (gmb) obj;
                gmbVar.J0.e();
                if (z) {
                    f2 = gmbVar.x.c;
                }
                gmbVar.f0 = f2;
                bf8 currentPeerView = gmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                gmbVar.w.invalidate();
                gmbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                a1c a1cVar = (a1c) obj;
                if (!z) {
                    f = 0.0f;
                }
                a1cVar.N = f;
                a1cVar.invalidate();
                return;
            case 8:
                l3c l3cVar = (l3c) obj;
                if (!z) {
                    f = 0.0f;
                }
                l3cVar.E = f;
                return;
            case 9:
                kbc kbcVar = (kbc) obj;
                long j = kbcVar.f;
                if (kbcVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    kbcVar.V = f;
                    kbcVar.m();
                    kbcVar.W = false;
                    ImageView imageView = kbcVar.I;
                    int i3 = 2131231894;
                    if (kbcVar.T) {
                        i = 2131231894;
                    } else {
                        i = 2131231891;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = kbcVar.H;
                    if (!kbcVar.T) {
                        i3 = 2131231892;
                    }
                    imageView2.setImageResource(i3);
                    kbcVar.e0 = null;
                    ij7.s1(kbcVar.e).a4.edit().putBoolean(a37.n(j, "topicssidetabs"), kbcVar.U).putBoolean(a37.n(j, "topicssidetabsb"), kbcVar.T).apply();
                    Boolean bool = kbcVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = kbcVar.d0.booleanValue();
                        kbcVar.d0 = null;
                        kbcVar.a(booleanValue);
                    }
                    bm.f3(new vtb(this, (byte) 18));
                    return;
                }
                return;
            case 10:
                fbc fbcVar = (fbc) obj;
                if (!z) {
                    f = 0.0f;
                }
                fbcVar.G = f;
                fbcVar.h();
                return;
            case 11:
                jbc jbcVar = (jbc) obj;
                if (!z) {
                    f = 0.0f;
                }
                jbcVar.V = f;
                jbcVar.h();
                jbcVar.g();
                return;
            case 12:
                ikc ikcVar = (ikc) obj;
                AnimatorSet animatorSet = ikcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        ikcVar.k1.setVisibility(4);
                    }
                    ikcVar.j1 = null;
                    return;
                }
                return;
            case 13:
                xlc xlcVar = (xlc) obj;
                AnimatorSet animatorSet2 = xlcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        xlcVar.n1.setVisibility(4);
                    }
                    xlcVar.o1 = null;
                    return;
                }
                return;
            case 14:
                lwc lwcVar = (lwc) obj;
                lwcVar.w = null;
                if (z) {
                    TextView[] textViewArr = lwcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!lwcVar.H && (drawable = (drawableArr = lwcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                lwcVar.H = false;
                if (!lwcVar.P) {
                    lwcVar.n = lwcVar.r;
                }
                lwcVar.s = 0.0f;
                lwcVar.invalidate();
                return;
            case 15:
                q5d q5dVar = (q5d) obj;
                AnimatorSet animatorSet3 = q5dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q5dVar.f = null;
                    if (!z) {
                        q5dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                u7d u7dVar = (u7d) obj;
                gu0 gu0Var = u7dVar.W;
                if (!u7dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                u7dVar.V = f;
                gu0Var.setAlpha(f);
                u7dVar.invalidate();
                if (u7dVar.U) {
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
