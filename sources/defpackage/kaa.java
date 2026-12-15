package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class kaa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public kaa(byte b, Object obj, boolean z) {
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
                ((cla) obj).n = null;
                return;
            case 2:
                ((tsa) obj).T1 = null;
                return;
            case 12:
                tkc tkcVar = (tkc) obj;
                AnimatorSet animatorSet = tkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    tkcVar.j1 = null;
                    return;
                }
                return;
            case 13:
                jmc jmcVar = (jmc) obj;
                AnimatorSet animatorSet2 = jmcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jmcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                e6d e6dVar = (e6d) obj;
                AnimatorSet animatorSet3 = e6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    e6dVar.f = null;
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
        ii5 ii5Var;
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
                laa laaVar = (laa) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = laaVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                laaVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(laaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = bm.s(laaVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                laaVar.O = null;
                return;
            case 1:
                cla claVar = (cla) obj;
                if (claVar.n != null && (ii5Var = claVar.r) != null) {
                    if (!z) {
                        ii5Var.setVisibility(4);
                    }
                    claVar.n = null;
                    return;
                }
                return;
            case 2:
                tsa tsaVar = (tsa) obj;
                if (tsaVar.T1 != null) {
                    tsaVar.T1 = null;
                    if (!z) {
                        tsaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                wsa wsaVar = (wsa) obj;
                ValueAnimator valueAnimator = wsaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    wsaVar.C0 = f;
                    wsaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                vjb vjbVar = (vjb) obj;
                if (z) {
                    vjbVar.setVisibility(8);
                }
                vjbVar.c = null;
                return;
            case 5:
                zlb zlbVar = (zlb) obj;
                if (!z) {
                    zlbVar.W0.setVisibility(8);
                }
                zlbVar.g2 = null;
                return;
            case 6:
                smb smbVar = (smb) obj;
                smbVar.J0.e();
                if (z) {
                    f2 = smbVar.x.c;
                }
                smbVar.f0 = f2;
                hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                smbVar.w.invalidate();
                smbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                l1c l1cVar = (l1c) obj;
                if (!z) {
                    f = 0.0f;
                }
                l1cVar.N = f;
                l1cVar.invalidate();
                return;
            case 8:
                w3c w3cVar = (w3c) obj;
                if (!z) {
                    f = 0.0f;
                }
                w3cVar.E = f;
                return;
            case 9:
                vbc vbcVar = (vbc) obj;
                long j = vbcVar.f;
                if (vbcVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    vbcVar.V = f;
                    vbcVar.m();
                    vbcVar.W = false;
                    ImageView imageView = vbcVar.I;
                    int i3 = 2131231894;
                    if (vbcVar.T) {
                        i = 2131231894;
                    } else {
                        i = 2131231891;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = vbcVar.H;
                    if (!vbcVar.T) {
                        i3 = 2131231892;
                    }
                    imageView2.setImageResource(i3);
                    vbcVar.e0 = null;
                    oj7.s1(vbcVar.e).a4.edit().putBoolean(g37.n(j, "topicssidetabs"), vbcVar.U).putBoolean(g37.n(j, "topicssidetabsb"), vbcVar.T).apply();
                    Boolean bool = vbcVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = vbcVar.d0.booleanValue();
                        vbcVar.d0 = null;
                        vbcVar.a(booleanValue);
                    }
                    bm.f3(new wrb(this, (byte) 19));
                    return;
                }
                return;
            case 10:
                qbc qbcVar = (qbc) obj;
                if (!z) {
                    f = 0.0f;
                }
                qbcVar.G = f;
                qbcVar.h();
                return;
            case 11:
                ubc ubcVar = (ubc) obj;
                if (!z) {
                    f = 0.0f;
                }
                ubcVar.V = f;
                ubcVar.h();
                ubcVar.g();
                return;
            case 12:
                tkc tkcVar = (tkc) obj;
                AnimatorSet animatorSet = tkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        tkcVar.k1.setVisibility(4);
                    }
                    tkcVar.j1 = null;
                    return;
                }
                return;
            case 13:
                jmc jmcVar = (jmc) obj;
                AnimatorSet animatorSet2 = jmcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jmcVar.n1.setVisibility(4);
                    }
                    jmcVar.o1 = null;
                    return;
                }
                return;
            case 14:
                ywc ywcVar = (ywc) obj;
                ywcVar.w = null;
                if (z) {
                    TextView[] textViewArr = ywcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!ywcVar.H && (drawable = (drawableArr = ywcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                ywcVar.H = false;
                if (!ywcVar.P) {
                    ywcVar.n = ywcVar.r;
                }
                ywcVar.s = 0.0f;
                ywcVar.invalidate();
                return;
            case 15:
                e6d e6dVar = (e6d) obj;
                AnimatorSet animatorSet3 = e6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    e6dVar.f = null;
                    if (!z) {
                        e6dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                i8d i8dVar = (i8d) obj;
                gu0 gu0Var = i8dVar.W;
                if (!i8dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                i8dVar.V = f;
                gu0Var.setAlpha(f);
                i8dVar.invalidate();
                if (i8dVar.U) {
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
