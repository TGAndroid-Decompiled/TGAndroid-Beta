package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;
public final class l91 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public l91(y42 y42Var, ni9 ni9Var) {
        this.a = (byte) 28;
        this.b = y42Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((w62) this.b).a.d0 = null;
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
                ((wb1) obj).x = null;
                return;
            case 2:
                ad1 ad1Var = ((uc1) obj).h0;
                if (ad1Var.g0 == animator) {
                    ad1Var.g0 = null;
                    ad1Var.f.getEditText().setScrollY(ad1Var.c0);
                    return;
                }
                return;
            case 3:
                fh1 fh1Var = (fh1) ((y) obj).b;
                if (animator.equals(fh1Var.S)) {
                    fh1Var.S = null;
                    return;
                }
                return;
            case 4:
                fh1 fh1Var2 = (fh1) obj;
                if (animator.equals(fh1Var2.S)) {
                    fh1Var2.S = null;
                    return;
                }
                return;
            case 5:
                ((ci1) obj).I.setVisibility(8);
                return;
            case 6:
                fj1 fj1Var = (fj1) obj;
                pi1 pi1Var = fj1Var.n0;
                if (pi1Var != null) {
                    if (pi1Var.getParent() != null) {
                        ((ViewGroup) fj1Var.n0.getParent()).removeView(fj1Var.n0);
                    }
                    fj1Var.n0 = null;
                }
                fj1Var.p0 = null;
                super.onAnimationEnd(animator);
                return;
            case 7:
                jq1 jq1Var = (jq1) obj;
                if (jq1Var.a) {
                    jq1Var.d.setTranslationY(0.0f);
                }
                if (jq1Var.b) {
                    jq1Var.e.setTranslationY(0.0f);
                }
                if (jq1Var.f) {
                    jq1Var.h.setTranslationY(0.0f);
                }
                mf0 mf0Var = jq1Var.c;
                if (mf0Var != null) {
                    mf0Var.setTranslationY(0.0f);
                }
                jq1Var.n.X2[1] = null;
                return;
            case 8:
                ps1 ps1Var = (ps1) obj;
                ps1Var.setAnimatedTop(0);
                View view = ps1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ps1Var.v2.setTranslationY(((1.0f - ps1Var.getTopViewEnterProgress()) * ps1Var.v2.getLayoutParams().height) + ps1Var.I2);
                }
                ps1Var.Z7.Q9 = null;
                return;
            case 9:
                gu1 gu1Var = (gu1) ((v5) obj).c;
                r rVar = gu1Var.c.R.r3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    gu1Var.c.R.r3.m();
                    gu1Var.c.R.r3.setVisibility(4);
                    return;
                }
                return;
            case 10:
                gu1 gu1Var2 = (gu1) obj;
                iu1 iu1Var = gu1Var2.c;
                ArrayList arrayList = iu1Var.R.G6;
                yd2 yd2Var = gu1Var2.b;
                arrayList.remove(yd2Var);
                View view2 = iu1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    iu1Var.R.B0.invalidate();
                }
                yd2Var.setAlpha(1.0f);
                yd2Var.getTransitionParams().y0 = false;
                return;
            case 11:
                ((xy1) obj).f.c0.setVisibility(8);
                return;
            case 12:
                ((b02) obj).g0 = 1.0f;
                return;
            case 13:
                ((u22) ((s12) obj).d).A0.setVisibility(8);
                return;
            case 14:
                ((v12) obj).d.B0.setVisibility(8);
                return;
            case 15:
                ((p32) obj).T.setVisibility(8);
                return;
            case 16:
                super.onAnimationEnd(animator);
                b52 b52Var = (b52) obj;
                b52Var.L.setVisibility(8);
                b52Var.o();
                b52Var.J = (byte) 0;
                p42 p42Var = b52Var.K;
                p42Var.setAlpha(1.0f);
                p42Var.setScaleX(1.0f);
                p42Var.setScaleY(1.0f);
                p42Var.setTranslationX(0.0f);
                p42Var.invalidate();
                return;
            case 17:
                b52 b52Var2 = ((a52) obj).Y;
                if (b52Var2.T.getTag() == null) {
                    b52Var2.T.setVisibility(4);
                }
                b52Var2.U = null;
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w62) obj).a;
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
                l92 l92Var = (l92) obj;
                if (l92Var.c0 == animator) {
                    l92Var.c0 = null;
                    l92Var.a0 = false;
                    l92.c0(l92Var);
                    return;
                }
                return;
            case 22:
                ((qa2) obj).w.setVisibility(4);
                return;
            case 23:
                zb7 zb7Var = (zb7) obj;
                zb7Var.j = false;
                zb7Var.i = false;
                return;
            case 24:
                hf2 hf2Var = (hf2) obj;
                hf2Var.M = 0.0f;
                hf2Var.L = 1.0f;
                yr1 yr1Var = hf2Var.b0;
                if (yr1Var != null) {
                    yr1Var.invalidate();
                }
                hf2Var.U.invalidate();
                ep1 ep1Var = hf2Var.Z;
                if (ep1Var != null) {
                    ep1Var.run();
                    hf2Var.Z = null;
                    return;
                }
                return;
            case 25:
                dg2 dg2Var = (dg2) obj;
                dg2Var.setVisibility(8);
                cg2 cg2Var = dg2Var.b;
                if (cg2Var != null) {
                    dg2Var.removeView(cg2Var);
                    dg2Var.b = null;
                }
                dg2Var.e = null;
                return;
            case 26:
                vg2 vg2Var = (vg2) obj;
                q3c q3cVar = vg2Var.G1;
                if (q3cVar != null) {
                    if (q3cVar.getParent() != null) {
                        ((ViewGroup) vg2Var.G1.getParent()).removeView(vg2Var.G1);
                    }
                    vg2Var.G1 = null;
                }
                vg2Var.I1 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                q3c q3cVar2 = (q3c) obj;
                q3cVar2.c = null;
                q3cVar2.a.setShader(null);
                q3cVar2.n = null;
                q3cVar2.r = null;
                q3cVar2.setImageDrawable(null);
                bm.F2(q3cVar2);
                return;
            case 28:
                y42 y42Var = (y42) obj;
                po4 po4Var = y42Var.b;
                po4Var.setAlpha(1.0f);
                ni9.w0(po4Var);
                ((ji2) y42Var.d).c.removeView(po4Var);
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
                v91 v91Var = (v91) this.b;
                for (int i = 0; i < v91Var.b.getChildCount(); i++) {
                    int i2 = v91Var.Q;
                    int i3 = v91Var.R;
                    int i4 = s91.E;
                    ((s91) v91Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public l91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
