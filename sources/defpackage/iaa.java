package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class iaa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public iaa(byte b, Object obj, boolean z) {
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
                ((ala) obj).n = null;
                return;
            case 2:
                ((rsa) obj).T1 = null;
                return;
            case 12:
                rkc rkcVar = (rkc) obj;
                AnimatorSet animatorSet = rkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    rkcVar.j1 = null;
                    return;
                }
                return;
            case 13:
                gmc gmcVar = (gmc) obj;
                AnimatorSet animatorSet2 = gmcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    gmcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                c6d c6dVar = (c6d) obj;
                AnimatorSet animatorSet3 = c6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    c6dVar.f = null;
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
        gi5 gi5Var;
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
                jaa jaaVar = (jaa) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = jaaVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                jaaVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(jaaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = bm.s(jaaVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                jaaVar.O = null;
                return;
            case 1:
                ala alaVar = (ala) obj;
                if (alaVar.n != null && (gi5Var = alaVar.r) != null) {
                    if (!z) {
                        gi5Var.setVisibility(4);
                    }
                    alaVar.n = null;
                    return;
                }
                return;
            case 2:
                rsa rsaVar = (rsa) obj;
                if (rsaVar.T1 != null) {
                    rsaVar.T1 = null;
                    if (!z) {
                        rsaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                usa usaVar = (usa) obj;
                ValueAnimator valueAnimator = usaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    usaVar.C0 = f;
                    usaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                tjb tjbVar = (tjb) obj;
                if (z) {
                    tjbVar.setVisibility(8);
                }
                tjbVar.c = null;
                return;
            case 5:
                xlb xlbVar = (xlb) obj;
                if (!z) {
                    xlbVar.W0.setVisibility(8);
                }
                xlbVar.g2 = null;
                return;
            case 6:
                qmb qmbVar = (qmb) obj;
                qmbVar.J0.e();
                if (z) {
                    f2 = qmbVar.x.c;
                }
                qmbVar.f0 = f2;
                ff8 currentPeerView = qmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                qmbVar.w.invalidate();
                qmbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                j1c j1cVar = (j1c) obj;
                if (!z) {
                    f = 0.0f;
                }
                j1cVar.N = f;
                j1cVar.invalidate();
                return;
            case 8:
                u3c u3cVar = (u3c) obj;
                if (!z) {
                    f = 0.0f;
                }
                u3cVar.E = f;
                return;
            case 9:
                tbc tbcVar = (tbc) obj;
                long j = tbcVar.f;
                if (tbcVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    tbcVar.V = f;
                    tbcVar.m();
                    tbcVar.W = false;
                    ImageView imageView = tbcVar.I;
                    int i3 = 2131231894;
                    if (tbcVar.T) {
                        i = 2131231894;
                    } else {
                        i = 2131231891;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = tbcVar.H;
                    if (!tbcVar.T) {
                        i3 = 2131231892;
                    }
                    imageView2.setImageResource(i3);
                    tbcVar.e0 = null;
                    mj7.s1(tbcVar.e).a4.edit().putBoolean(e37.n(j, "topicssidetabs"), tbcVar.U).putBoolean(e37.n(j, "topicssidetabsb"), tbcVar.T).apply();
                    Boolean bool = tbcVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = tbcVar.d0.booleanValue();
                        tbcVar.d0 = null;
                        tbcVar.a(booleanValue);
                    }
                    bm.f3(new fub(this, (byte) 18));
                    return;
                }
                return;
            case 10:
                obc obcVar = (obc) obj;
                if (!z) {
                    f = 0.0f;
                }
                obcVar.G = f;
                obcVar.h();
                return;
            case 11:
                sbc sbcVar = (sbc) obj;
                if (!z) {
                    f = 0.0f;
                }
                sbcVar.V = f;
                sbcVar.h();
                sbcVar.g();
                return;
            case 12:
                rkc rkcVar = (rkc) obj;
                AnimatorSet animatorSet = rkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        rkcVar.k1.setVisibility(4);
                    }
                    rkcVar.j1 = null;
                    return;
                }
                return;
            case 13:
                gmc gmcVar = (gmc) obj;
                AnimatorSet animatorSet2 = gmcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        gmcVar.n1.setVisibility(4);
                    }
                    gmcVar.o1 = null;
                    return;
                }
                return;
            case 14:
                wwc wwcVar = (wwc) obj;
                wwcVar.w = null;
                if (z) {
                    TextView[] textViewArr = wwcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!wwcVar.H && (drawable = (drawableArr = wwcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                wwcVar.H = false;
                if (!wwcVar.P) {
                    wwcVar.n = wwcVar.r;
                }
                wwcVar.s = 0.0f;
                wwcVar.invalidate();
                return;
            case 15:
                c6d c6dVar = (c6d) obj;
                AnimatorSet animatorSet3 = c6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    c6dVar.f = null;
                    if (!z) {
                        c6dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                g8d g8dVar = (g8d) obj;
                gu0 gu0Var = g8dVar.W;
                if (!g8dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                g8dVar.V = f;
                gu0Var.setAlpha(f);
                g8dVar.invalidate();
                if (g8dVar.U) {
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
