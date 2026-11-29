package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;
public final class c91 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public c91(s42 s42Var, ia9 ia9Var) {
        this.a = (byte) 28;
        this.b = s42Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 19:
                ((n62) this.b).a.P = null;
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
                ((nb1) obj).x = null;
                return;
            case 2:
                rc1 rc1Var = ((lc1) obj).d0;
                if (rc1Var.g0 == animator) {
                    rc1Var.g0 = null;
                    rc1Var.f.getEditText().setScrollY(rc1Var.c0);
                    return;
                }
                return;
            case 3:
                wg1 wg1Var = (wg1) ((y) obj).b;
                if (animator.equals(wg1Var.S)) {
                    wg1Var.S = null;
                    return;
                }
                return;
            case 4:
                wg1 wg1Var2 = (wg1) obj;
                if (animator.equals(wg1Var2.S)) {
                    wg1Var2.S = null;
                    return;
                }
                return;
            case 5:
                ((th1) obj).I.setVisibility(8);
                return;
            case 6:
                wi1 wi1Var = (wi1) obj;
                gi1 gi1Var = wi1Var.n0;
                if (gi1Var != null) {
                    if (gi1Var.getParent() != null) {
                        ((ViewGroup) wi1Var.n0.getParent()).removeView(wi1Var.n0);
                    }
                    wi1Var.n0 = null;
                }
                wi1Var.p0 = null;
                super.onAnimationEnd(animator);
                return;
            case 7:
                dq1 dq1Var = (dq1) obj;
                if (dq1Var.a) {
                    dq1Var.d.setTranslationY(0.0f);
                }
                if (dq1Var.b) {
                    dq1Var.e.setTranslationY(0.0f);
                }
                if (dq1Var.f) {
                    dq1Var.h.setTranslationY(0.0f);
                }
                df0 df0Var = dq1Var.c;
                if (df0Var != null) {
                    df0Var.setTranslationY(0.0f);
                }
                dq1Var.n.W2[1] = null;
                return;
            case 8:
                ns1 ns1Var = (ns1) obj;
                ns1Var.setAnimatedTop(0);
                View view = ns1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ns1Var.v2.setTranslationY(((1.0f - ns1Var.getTopViewEnterProgress()) * ns1Var.v2.getLayoutParams().height) + ns1Var.I2);
                }
                ns1Var.j8.N9 = null;
                return;
            case 9:
                gu1 gu1Var = (gu1) ((v5) obj).c;
                r rVar = gu1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    gu1Var.c.R.q3.m();
                    gu1Var.c.R.q3.setVisibility(4);
                    return;
                }
                return;
            case 10:
                gu1 gu1Var2 = (gu1) obj;
                iu1 iu1Var = gu1Var2.c;
                ArrayList arrayList = iu1Var.R.F6;
                bd2 bd2Var = gu1Var2.b;
                arrayList.remove(bd2Var);
                View view2 = iu1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    iu1Var.R.A0.invalidate();
                }
                bd2Var.setAlpha(1.0f);
                bd2Var.getTransitionParams().y0 = false;
                return;
            case 11:
                ((xy1) obj).f.c0.setVisibility(8);
                return;
            case 12:
                ((a02) obj).g0 = 1.0f;
                return;
            case 13:
                ((o22) ((r12) obj).d).t1.setVisibility(8);
                return;
            case 14:
                ((u12) obj).d.u1.setVisibility(8);
                return;
            case 15:
                o22 o22Var = (o22) obj;
                o22Var.W2 = null;
                if (!o22Var.n3) {
                    if (o22Var.U2.getTag() == null && o22Var.N2 == 0 && !o22Var.Q2) {
                        o22Var.X2.setVisibility(4);
                    }
                    o22Var.f3.setVisibility(4);
                    return;
                }
                r7 r7Var = o22Var.b3;
                if (r7Var != null) {
                    r7Var.setVisibility(4);
                    return;
                }
                return;
            case 16:
                ((k32) obj).J.setVisibility(8);
                return;
            case 17:
                super.onAnimationEnd(animator);
                v42 v42Var = (v42) obj;
                v42Var.s.setVisibility(8);
                v42Var.n = (byte) 0;
                j42 j42Var = v42Var.r;
                j42Var.setAlpha(1.0f);
                j42Var.setScaleX(1.0f);
                j42Var.setScaleY(1.0f);
                j42Var.setTranslationX(0.0f);
                j42Var.invalidate();
                return;
            case 18:
                v42 v42Var2 = ((u42) obj).Y;
                if (v42Var2.I.getTag() == null) {
                    v42Var2.I.setVisibility(4);
                }
                v42Var2.J = null;
                return;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((n62) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.P)) {
                    chatAttachAlertPhotoLayout.d0 = true;
                    chatAttachAlertPhotoLayout.P = null;
                    return;
                }
                return;
            case 20:
                e72 e72Var = (e72) obj;
                f72 f72Var = e72Var.Q;
                f72Var.K = null;
                f72Var.L = false;
                e72Var.invalidate();
                return;
            case 21:
                c72 c72Var = (c72) obj;
                c72Var.b.R = true;
                c72Var.O.z.invalidate();
                return;
            case 22:
                ((w92) obj).w.setVisibility(4);
                return;
            case 23:
                m67 m67Var = (m67) obj;
                m67Var.j = false;
                m67Var.i = false;
                return;
            case 24:
                ge2 ge2Var = (ge2) obj;
                ge2Var.M = 0.0f;
                ge2Var.L = 1.0f;
                wr1 wr1Var = ge2Var.b0;
                if (wr1Var != null) {
                    wr1Var.invalidate();
                }
                ge2Var.U.invalidate();
                zo1 zo1Var = ge2Var.Z;
                if (zo1Var != null) {
                    zo1Var.run();
                    ge2Var.Z = null;
                    return;
                }
                return;
            case 25:
                cf2 cf2Var = (cf2) obj;
                cf2Var.setVisibility(8);
                bf2 bf2Var = cf2Var.b;
                if (bf2Var != null) {
                    cf2Var.removeView(bf2Var);
                    cf2Var.b = null;
                }
                cf2Var.e = null;
                return;
            case 26:
                uf2 uf2Var = (uf2) obj;
                wtb wtbVar = uf2Var.K1;
                if (wtbVar != null) {
                    if (wtbVar.getParent() != null) {
                        ((ViewGroup) uf2Var.K1.getParent()).removeView(uf2Var.K1);
                    }
                    uf2Var.K1 = null;
                }
                uf2Var.M1 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                wtb wtbVar2 = (wtb) obj;
                wtbVar2.c = null;
                wtbVar2.a.setShader(null);
                wtbVar2.n = null;
                wtbVar2.r = null;
                wtbVar2.setImageDrawable(null);
                hm.B2(wtbVar2);
                return;
            case 28:
                s42 s42Var = (s42) obj;
                xl4 xl4Var = s42Var.b;
                xl4Var.setAlpha(1.0f);
                ia9.w0(xl4Var);
                ((hh2) s42Var.d).c.removeView(xl4Var);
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
                m91 m91Var = (m91) this.b;
                for (int i = 0; i < m91Var.b.getChildCount(); i++) {
                    int i2 = m91Var.Q;
                    int i3 = m91Var.R;
                    int i4 = j91.E;
                    ((j91) m91Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public c91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
