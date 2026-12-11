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

    public l91(e52 e52Var, kf9 kf9Var) {
        this.a = (byte) 28;
        this.b = e52Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((c72) this.b).a.d0 = null;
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
                nq1 nq1Var = (nq1) obj;
                if (nq1Var.a) {
                    nq1Var.d.setTranslationY(0.0f);
                }
                if (nq1Var.b) {
                    nq1Var.e.setTranslationY(0.0f);
                }
                if (nq1Var.f) {
                    nq1Var.h.setTranslationY(0.0f);
                }
                lf0 lf0Var = nq1Var.c;
                if (lf0Var != null) {
                    lf0Var.setTranslationY(0.0f);
                }
                nq1Var.n.W2[1] = null;
                return;
            case 8:
                ws1 ws1Var = (ws1) obj;
                ws1Var.setAnimatedTop(0);
                View view = ws1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ws1Var.v2.setTranslationY(((1.0f - ws1Var.getTopViewEnterProgress()) * ws1Var.v2.getLayoutParams().height) + ws1Var.I2);
                }
                ws1Var.a8.O9 = null;
                return;
            case 9:
                ou1 ou1Var = (ou1) ((v5) obj).c;
                r rVar = ou1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    ou1Var.c.R.q3.m();
                    ou1Var.c.R.q3.setVisibility(4);
                    return;
                }
                return;
            case 10:
                ou1 ou1Var2 = (ou1) obj;
                qu1 qu1Var = ou1Var2.c;
                ArrayList arrayList = qu1Var.R.F6;
                td2 td2Var = ou1Var2.b;
                arrayList.remove(td2Var);
                View view2 = qu1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    qu1Var.R.A0.invalidate();
                }
                td2Var.setAlpha(1.0f);
                td2Var.getTransitionParams().y0 = false;
                return;
            case 11:
                ((ez1) obj).f.c0.setVisibility(8);
                return;
            case 12:
                ((i02) obj).g0 = 1.0f;
                return;
            case 13:
                ((b32) ((z12) obj).d).A0.setVisibility(8);
                return;
            case 14:
                ((c22) obj).d.B0.setVisibility(8);
                return;
            case 15:
                ((w32) obj).T.setVisibility(8);
                return;
            case 16:
                super.onAnimationEnd(animator);
                h52 h52Var = (h52) obj;
                h52Var.L.setVisibility(8);
                h52Var.d.e.g();
                h52Var.J = (byte) 0;
                v42 v42Var = h52Var.K;
                v42Var.setAlpha(1.0f);
                v42Var.setScaleX(1.0f);
                v42Var.setScaleY(1.0f);
                v42Var.setTranslationX(0.0f);
                v42Var.invalidate();
                return;
            case 17:
                h52 h52Var2 = ((g52) obj).Y;
                if (h52Var2.T.getTag() == null) {
                    h52Var2.T.setVisibility(4);
                }
                h52Var2.U = null;
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((c72) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.d0)) {
                    chatAttachAlertPhotoLayout.o0 = true;
                    chatAttachAlertPhotoLayout.d0 = null;
                    return;
                }
                return;
            case 19:
                u72 u72Var = (u72) obj;
                v72 v72Var = u72Var.Q;
                v72Var.V = null;
                v72Var.W = false;
                u72Var.invalidate();
                return;
            case 20:
                s72 s72Var = (s72) obj;
                s72Var.b.R = true;
                s72Var.O.z.invalidate();
                return;
            case 21:
                q92 q92Var = (q92) obj;
                if (q92Var.c0 == animator) {
                    q92Var.c0 = null;
                    q92Var.a0 = false;
                    q92.c0(q92Var);
                    return;
                }
                return;
            case 22:
                ((oa2) obj).w.setVisibility(4);
                return;
            case 23:
                w97 w97Var = (w97) obj;
                w97Var.j = false;
                w97Var.i = false;
                return;
            case 24:
                ye2 ye2Var = (ye2) obj;
                ye2Var.M = 0.0f;
                ye2Var.L = 1.0f;
                fs1 fs1Var = ye2Var.b0;
                if (fs1Var != null) {
                    fs1Var.invalidate();
                }
                ye2Var.U.invalidate();
                jp1 jp1Var = ye2Var.Z;
                if (jp1Var != null) {
                    jp1Var.run();
                    ye2Var.Z = null;
                    return;
                }
                return;
            case 25:
                uf2 uf2Var = (uf2) obj;
                uf2Var.setVisibility(8);
                tf2 tf2Var = uf2Var.b;
                if (tf2Var != null) {
                    uf2Var.removeView(tf2Var);
                    uf2Var.b = null;
                }
                uf2Var.e = null;
                return;
            case 26:
                mg2 mg2Var = (mg2) obj;
                dzb dzbVar = mg2Var.G1;
                if (dzbVar != null) {
                    if (dzbVar.getParent() != null) {
                        ((ViewGroup) mg2Var.G1.getParent()).removeView(mg2Var.G1);
                    }
                    mg2Var.G1 = null;
                }
                mg2Var.I1 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                dzb dzbVar2 = (dzb) obj;
                dzbVar2.c = null;
                dzbVar2.a.setShader(null);
                dzbVar2.n = null;
                dzbVar2.r = null;
                dzbVar2.setImageDrawable(null);
                am.E2(dzbVar2);
                return;
            case 28:
                e52 e52Var = (e52) obj;
                ao4 ao4Var = e52Var.b;
                ao4Var.setAlpha(1.0f);
                kf9.w0(ao4Var);
                ((zh2) e52Var.d).c.removeView(ao4Var);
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
