package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;
public final class a91 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public a91(a52 a52Var, ad9 ad9Var) {
        this.a = (byte) 28;
        this.b = a52Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((x62) this.b).a.d0 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((mb1) obj).x = null;
                return;
            case 2:
                qc1 qc1Var = ((kc1) obj).h0;
                if (qc1Var.g0 == animator) {
                    qc1Var.g0 = null;
                    qc1Var.f.getEditText().setScrollY(qc1Var.c0);
                    return;
                }
                return;
            case 3:
                yg1 yg1Var = (yg1) ((y) obj).b;
                if (animator.equals(yg1Var.S)) {
                    yg1Var.S = null;
                    return;
                }
                return;
            case 4:
                yg1 yg1Var2 = (yg1) obj;
                if (animator.equals(yg1Var2.S)) {
                    yg1Var2.S = null;
                    return;
                }
                return;
            case 5:
                ((vh1) obj).I.setVisibility(8);
                return;
            case 6:
                yi1 yi1Var = (yi1) obj;
                ii1 ii1Var = yi1Var.n0;
                if (ii1Var != null) {
                    if (ii1Var.getParent() != null) {
                        ((ViewGroup) yi1Var.n0.getParent()).removeView(yi1Var.n0);
                    }
                    yi1Var.n0 = null;
                }
                yi1Var.p0 = null;
                super.onAnimationEnd(animator);
                return;
            case 7:
                fq1 fq1Var = (fq1) obj;
                if (fq1Var.a) {
                    fq1Var.d.setTranslationY(0.0f);
                }
                if (fq1Var.b) {
                    fq1Var.e.setTranslationY(0.0f);
                }
                if (fq1Var.f) {
                    fq1Var.h.setTranslationY(0.0f);
                }
                bf0 bf0Var = fq1Var.c;
                if (bf0Var != null) {
                    bf0Var.setTranslationY(0.0f);
                }
                fq1Var.n.W2[1] = null;
                return;
            case 8:
                os1 os1Var = (os1) obj;
                os1Var.setAnimatedTop(0);
                View view = os1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    os1Var.v2.setTranslationY(((1.0f - os1Var.getTopViewEnterProgress()) * os1Var.v2.getLayoutParams().height) + os1Var.I2);
                }
                os1Var.c8.O9 = null;
                return;
            case 9:
                ju1 ju1Var = (ju1) ((v5) obj).c;
                r rVar = ju1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    ju1Var.c.R.q3.m();
                    ju1Var.c.R.q3.setVisibility(4);
                    return;
                }
                return;
            case 10:
                ju1 ju1Var2 = (ju1) obj;
                lu1 lu1Var = ju1Var2.c;
                ArrayList arrayList = lu1Var.R.F6;
                md2 md2Var = ju1Var2.b;
                arrayList.remove(md2Var);
                View view2 = lu1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    lu1Var.R.A0.invalidate();
                }
                md2Var.setAlpha(1.0f);
                md2Var.getTransitionParams().y0 = false;
                return;
            case 11:
                ((az1) obj).f.c0.setVisibility(8);
                return;
            case 12:
                ((d02) obj).g0 = 1.0f;
                return;
            case 13:
                ((x22) ((v12) obj).d).A0.setVisibility(8);
                return;
            case 14:
                ((y12) obj).d.B0.setVisibility(8);
                return;
            case 15:
                ((s32) obj).T.setVisibility(8);
                return;
            case 16:
                super.onAnimationEnd(animator);
                d52 d52Var = (d52) obj;
                d52Var.L.setVisibility(8);
                d52Var.d.e.g();
                d52Var.J = (byte) 0;
                r42 r42Var = d52Var.K;
                r42Var.setAlpha(1.0f);
                r42Var.setScaleX(1.0f);
                r42Var.setScaleY(1.0f);
                r42Var.setTranslationX(0.0f);
                r42Var.invalidate();
                return;
            case 17:
                d52 d52Var2 = ((c52) obj).Y;
                if (d52Var2.T.getTag() == null) {
                    d52Var2.T.setVisibility(4);
                }
                d52Var2.U = null;
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((x62) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.d0)) {
                    chatAttachAlertPhotoLayout.o0 = true;
                    chatAttachAlertPhotoLayout.d0 = null;
                    return;
                }
                return;
            case 19:
                p72 p72Var = (p72) obj;
                q72 q72Var = p72Var.Q;
                q72Var.V = null;
                q72Var.W = false;
                p72Var.invalidate();
                return;
            case 20:
                n72 n72Var = (n72) obj;
                n72Var.b.R = true;
                n72Var.O.z.invalidate();
                return;
            case 21:
                k92 k92Var = (k92) obj;
                if (k92Var.c0 == animator) {
                    k92Var.c0 = null;
                    k92Var.a0 = false;
                    k92.c0(k92Var);
                    return;
                }
                return;
            case 22:
                ((ia2) obj).w.setVisibility(4);
                return;
            case 23:
                o87 o87Var = (o87) obj;
                o87Var.j = false;
                o87Var.i = false;
                return;
            case 24:
                re2 re2Var = (re2) obj;
                re2Var.M = 0.0f;
                re2Var.L = 1.0f;
                xr1 xr1Var = re2Var.b0;
                if (xr1Var != null) {
                    xr1Var.invalidate();
                }
                re2Var.U.invalidate();
                cp1 cp1Var = re2Var.Z;
                if (cp1Var != null) {
                    cp1Var.run();
                    re2Var.Z = null;
                    return;
                }
                return;
            case 25:
                nf2 nf2Var = (nf2) obj;
                nf2Var.setVisibility(8);
                mf2 mf2Var = nf2Var.b;
                if (mf2Var != null) {
                    nf2Var.removeView(mf2Var);
                    nf2Var.b = null;
                }
                nf2Var.e = null;
                return;
            case 26:
                fg2 fg2Var = (fg2) obj;
                qwb qwbVar = fg2Var.G1;
                if (qwbVar != null) {
                    if (qwbVar.getParent() != null) {
                        ((ViewGroup) fg2Var.G1.getParent()).removeView(fg2Var.G1);
                    }
                    fg2Var.G1 = null;
                }
                fg2Var.I1 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                qwb qwbVar2 = (qwb) obj;
                qwbVar2.c = null;
                qwbVar2.a.setShader(null);
                qwbVar2.n = null;
                qwbVar2.r = null;
                qwbVar2.setImageDrawable(null);
                pl.D2(qwbVar2);
                return;
            case 28:
                a52 a52Var = (a52) obj;
                mn4 mn4Var = a52Var.b;
                mn4Var.setAlpha(1.0f);
                ad9.w0(mn4Var);
                ((sh2) a52Var.d).c.removeView(mn4Var);
                return;
            case 29:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.H = null;
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                k91 k91Var = (k91) this.b;
                for (int i = 0; i < k91Var.b.getChildCount(); i++) {
                    int i2 = k91Var.Q;
                    int i3 = k91Var.R;
                    int i4 = h91.E;
                    ((h91) k91Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public a91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
