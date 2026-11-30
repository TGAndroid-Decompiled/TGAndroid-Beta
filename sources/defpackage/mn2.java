package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class mn2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public mn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        ut1 ut1Var;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                nn2 nn2Var = (nn2) obj;
                nn2Var.h = 1.0f;
                nn2Var.invalidate();
                return;
            case 1:
                oy2 oy2Var = (oy2) obj;
                oy2Var.l = 1.0f;
                oy2Var.o = null;
                oy2Var.p = null;
                oy2Var.q = null;
                View view = oy2Var.G;
                if (view != null) {
                    if (oy2Var.h == 0 && oy2Var.F) {
                        view.setVisibility(8);
                    }
                    oy2Var.G.invalidate();
                }
                oy2Var.c = -1;
                return;
            case 2:
                ((CropAreaView) obj).d0 = null;
                return;
            case 3:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            case 4:
                AnimatorSet[] animatorSetArr2 = ((z63) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 5:
                lg3 lg3Var = (lg3) obj;
                ng3 ng3Var = lg3Var.n;
                ng3Var.h = null;
                boolean z2 = ng3Var.s;
                mg3[] mg3VarArr = ng3Var.f;
                if (z2) {
                    mg3VarArr[1].setVisibility(8);
                } else {
                    mg3 mg3Var = mg3VarArr[0];
                    mg3VarArr[0] = mg3VarArr[1];
                    mg3VarArr[1] = mg3Var;
                    mg3Var.setVisibility(8);
                    if (ng3Var.f[0].f == ng3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ng3Var.x = z;
                    ng3Var.e.i(1.0f, ng3Var.f[0].f);
                }
                ng3Var.n = false;
                lg3Var.c = false;
                lg3Var.b = false;
                ng3.b0(ng3Var).setEnabled(true);
                ng3Var.e.setEnabled(true);
                return;
            case 6:
                super.onAnimationEnd(animator);
                ((ah3) obj).P.p = false;
                return;
            case 7:
                gi3 gi3Var = (gi3) obj;
                gi3Var.M.Z4(gi3Var.L, 0.0f);
                return;
            case 8:
                gk3 gk3Var = (gk3) obj;
                boolean z3 = gk3Var.H0;
                if (z3) {
                    f = 1.0f;
                }
                gk3Var.I0 = f;
                if (!z3) {
                    gk3Var.F0.setVisibility(8);
                }
                View view2 = gk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 9:
                gk3 gk3Var2 = ((zj3) obj).u0;
                gk3Var2.i3 = null;
                if (!gk3Var2.m3) {
                    fk3[] fk3VarArr = gk3Var2.f0;
                    fk3 fk3Var = fk3VarArr[0];
                    fk3 fk3Var2 = fk3VarArr[1];
                    fk3VarArr[0] = fk3Var2;
                    fk3VarArr[1] = fk3Var;
                    gk3Var2.A0.j(1.0f, fk3Var2.h);
                    gk3Var2.o5(false);
                    gk3Var2.E5(-1, true);
                    gk3Var2.f0[0].d.getClass();
                    gk3Var2.f0[1].d.getClass();
                }
                gk3Var2.f0[1].setVisibility(8);
                gk3Var2.i5(true);
                gk3Var2.j3 = false;
                gk3Var2.p3 = false;
                gk3.h1(gk3Var2).setEnabled(true);
                gk3Var2.A0.setEnabled(true);
                gk3Var2.L2(gk3Var2.f0[0]);
                return;
            case 10:
                super.onAnimationEnd(animator);
                ((ck3) obj).setScrollEnabled(true);
                return;
            case 11:
                int i = lm3.L;
                ((lm3) ((km3) obj).b).c();
                return;
            case 12:
                lm3 lm3Var = (lm3) obj;
                lm3Var.d = null;
                lm3Var.e();
                return;
            case 13:
                on3 on3Var = (on3) obj;
                if (on3Var.G0 <= 0.0f && (ut1Var = on3Var.F0) != null && on3Var.H0 == animator) {
                    ut1Var.t0(on3Var.I0);
                    on3Var.F0 = null;
                    return;
                }
                return;
            case 14:
                vu3 vu3Var = (vu3) obj;
                vu3Var.P = false;
                vu3Var.d.setTranslationY(0.0f);
                vu3Var.d.setAlpha(0.0f);
                vu3Var.c(0.0f);
                vu3Var.S = 0.0f;
                vu3Var.j();
                return;
            case 15:
                ((rv3) obj).a.I1 = false;
                return;
            case 16:
                super.onAnimationEnd(animator);
                ((qy3) obj).d = null;
                return;
            case 17:
                ((a34) obj).a0 = null;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((j24) obj).n = null;
                return;
            case 19:
                s34 s34Var = (s34) obj;
                if (s34Var.w == animator) {
                    s34Var.w = null;
                    return;
                }
                return;
            case 20:
                cf4 cf4Var = (cf4) obj;
                FrameLayout frameLayout = cf4Var.b;
                b81 b81Var = (b81) cf4Var.c;
                if (b81Var.getParent() != null) {
                    frameLayout.removeView(b81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) cf4Var.d);
                return;
            case 21:
                ((gh4) obj).a();
                return;
            case 22:
                oo4 oo4Var = (oo4) obj;
                oo4Var.w = 1.0f;
                oo4Var.invalidate();
                return;
            case 23:
                super.onAnimationEnd(animator);
                ku4 ku4Var = ((fu4) obj).b;
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                return;
            case 24:
                cv4 cv4Var = (cv4) ((cm0) obj).c;
                cv4Var.G.setVisibility(8);
                cv4Var.d.setVisibility(8);
                return;
            case 25:
                ((wx4) obj).b.v1.setVisibility(8);
                return;
            case 26:
                lb5 lb5Var = ((pa5) obj).o;
                lb5 lb5Var2 = lb5.s5;
                lb5Var.S0();
                lb5Var.b.invalidate();
                lb5Var.J1.invalidate();
                if (lb5Var.l2) {
                    lb5Var.l2 = false;
                    lb5Var.E0(true);
                    return;
                }
                return;
            case 27:
                super.onAnimationEnd(animator);
                bb5 bb5Var = (bb5) obj;
                bb5Var.G = null;
                lb5 lb5Var3 = bb5Var.L;
                lb5Var3.J1.invalidate();
                lb5Var3.T3.invalidate();
                lb5Var3.b.invalidate();
                lb5Var3.G1();
                bb5Var.H.clear();
                bb5Var.I.clear();
                return;
            case 28:
                mc5 mc5Var = ((ic5) obj).t0;
                if (mc5Var.x0.getParent() != null) {
                    mc5Var.a.removeView(mc5Var.x0);
                    return;
                }
                return;
            default:
                bd5 bd5Var = (bd5) obj;
                bd5Var.s = null;
                bd5Var.r = 1.0f;
                bd5Var.a();
                bd5Var.d();
                return;
        }
    }
}
