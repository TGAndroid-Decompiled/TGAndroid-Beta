package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class ln2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ln2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        a aVar;
        ut1 ut1Var;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                mn2 mn2Var = (mn2) obj;
                mn2Var.h = 1.0f;
                mn2Var.invalidate();
                return;
            case 1:
                my2 my2Var = (my2) obj;
                my2Var.l = 1.0f;
                my2Var.o = null;
                my2Var.p = null;
                my2Var.q = null;
                View view = my2Var.G;
                if (view != null) {
                    if (my2Var.h == 0 && my2Var.F) {
                        view.setVisibility(8);
                    }
                    my2Var.G.invalidate();
                }
                my2Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((w63) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 5:
                ig3 ig3Var = (ig3) obj;
                kg3 kg3Var = ig3Var.n;
                kg3Var.h = null;
                boolean z2 = kg3Var.s;
                jg3[] jg3VarArr = kg3Var.f;
                if (z2) {
                    jg3VarArr[1].setVisibility(8);
                } else {
                    jg3 jg3Var = jg3VarArr[0];
                    jg3VarArr[0] = jg3VarArr[1];
                    jg3VarArr[1] = jg3Var;
                    jg3Var.setVisibility(8);
                    if (kg3Var.f[0].f == kg3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kg3Var.x = z;
                    kg3Var.e.i(1.0f, kg3Var.f[0].f);
                }
                kg3Var.n = false;
                ig3Var.c = false;
                ig3Var.b = false;
                kg3.a0(kg3Var).setEnabled(true);
                kg3Var.e.setEnabled(true);
                return;
            case 6:
                super.onAnimationEnd(animator);
                ((xg3) obj).P.p = false;
                return;
            case 7:
                di3 di3Var = (di3) obj;
                di3Var.M.Z4(di3Var.L, 0.0f);
                return;
            case 8:
                dk3 dk3Var = (dk3) obj;
                boolean z3 = dk3Var.H0;
                if (z3) {
                    f = 1.0f;
                }
                dk3Var.I0 = f;
                if (!z3) {
                    dk3Var.F0.setVisibility(8);
                }
                View view2 = dk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 9:
                dk3 dk3Var2 = ((wj3) obj).o0;
                dk3Var2.i3 = null;
                if (!dk3Var2.m3) {
                    ck3[] ck3VarArr = dk3Var2.f0;
                    ck3 ck3Var = ck3VarArr[0];
                    ck3 ck3Var2 = ck3VarArr[1];
                    ck3VarArr[0] = ck3Var2;
                    ck3VarArr[1] = ck3Var;
                    dk3Var2.A0.j(1.0f, ck3Var2.h);
                    dk3Var2.o5(false);
                    dk3Var2.E5(-1, true);
                    dk3Var2.f0[0].d.getClass();
                    dk3Var2.f0[1].d.getClass();
                }
                dk3Var2.f0[1].setVisibility(8);
                dk3Var2.i5(true);
                dk3Var2.j3 = false;
                dk3Var2.p3 = false;
                aVar = ((e) dk3Var2).actionBar;
                aVar.setEnabled(true);
                dk3Var2.A0.setEnabled(true);
                dk3Var2.L2(dk3Var2.f0[0]);
                return;
            case 10:
                super.onAnimationEnd(animator);
                ((zj3) obj).setScrollEnabled(true);
                return;
            case 11:
                int i = jm3.L;
                ((jm3) ((im3) obj).b).c();
                return;
            case 12:
                jm3 jm3Var = (jm3) obj;
                jm3Var.d = null;
                jm3Var.e();
                return;
            case 13:
                ln3 ln3Var = (ln3) obj;
                if (ln3Var.G0 <= 0.0f && (ut1Var = ln3Var.F0) != null && ln3Var.H0 == animator) {
                    ut1Var.t0(ln3Var.I0);
                    ln3Var.F0 = null;
                    return;
                }
                return;
            case 14:
                su3 su3Var = (su3) obj;
                su3Var.P = false;
                su3Var.d.setTranslationY(0.0f);
                su3Var.d.setAlpha(0.0f);
                su3Var.c(0.0f);
                su3Var.S = 0.0f;
                su3Var.j();
                return;
            case 15:
                ((ov3) obj).a.I1 = false;
                return;
            case 16:
                super.onAnimationEnd(animator);
                ((ny3) obj).d = null;
                return;
            case 17:
                ((x24) obj).a0 = null;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((g24) obj).n = null;
                return;
            case 19:
                p34 p34Var = (p34) obj;
                if (p34Var.w == animator) {
                    p34Var.w = null;
                    return;
                }
                return;
            case 20:
                we4 we4Var = (we4) obj;
                FrameLayout frameLayout = we4Var.b;
                b81 b81Var = (b81) we4Var.c;
                if (b81Var.getParent() != null) {
                    frameLayout.removeView(b81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((fb) we4Var.d);
                return;
            case 21:
                ((ah4) obj).a();
                return;
            case 22:
                jo4 jo4Var = (jo4) obj;
                jo4Var.w = 1.0f;
                jo4Var.invalidate();
                return;
            case 23:
                super.onAnimationEnd(animator);
                fu4 fu4Var = ((au4) obj).b;
                fu4Var.b.d = 0.0f;
                fu4Var.e0 = null;
                fu4Var.j(fu4Var.M);
                return;
            case 24:
                tu4 tu4Var = (tu4) ((cm0) obj).c;
                tu4Var.G.setVisibility(8);
                tu4Var.d.setVisibility(8);
                return;
            case 25:
                ((bx4) obj).b.v1.setVisibility(8);
                return;
            case 26:
                ha5 ha5Var = ((l95) obj).o;
                ha5 ha5Var2 = ha5.s5;
                ha5Var.S0();
                ha5Var.b.invalidate();
                ha5Var.J1.invalidate();
                if (ha5Var.l2) {
                    ha5Var.l2 = false;
                    ha5Var.E0(true);
                    return;
                }
                return;
            case 27:
                super.onAnimationEnd(animator);
                x95 x95Var = (x95) obj;
                x95Var.G = null;
                ha5 ha5Var3 = x95Var.L;
                ha5Var3.J1.invalidate();
                ha5Var3.T3.invalidate();
                ha5Var3.b.invalidate();
                ha5Var3.G1();
                x95Var.H.clear();
                x95Var.I.clear();
                return;
            case 28:
                hb5 hb5Var = ((db5) obj).t0;
                if (hb5Var.x0.getParent() != null) {
                    hb5Var.a.removeView(hb5Var.x0);
                    return;
                }
                return;
            default:
                xb5 xb5Var = (xb5) obj;
                xb5Var.s = null;
                xb5Var.r = 1.0f;
                xb5Var.a();
                xb5Var.d();
                return;
        }
    }
}
