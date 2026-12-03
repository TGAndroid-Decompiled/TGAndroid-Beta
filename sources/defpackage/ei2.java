package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class ei2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ei2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        tu1 tu1Var;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.C = null;
                    return;
                }
                return;
            case 1:
                an2 an2Var = (an2) obj;
                an2Var.l = 1.0f;
                bn2 bn2Var = an2Var.p;
                if (bn2Var.n.contains(an2Var)) {
                    an2Var.c.K();
                    zm2 zm2Var = an2Var.d;
                    if (zm2Var != null) {
                        zm2Var.pause();
                        an2Var.d.release(null);
                        an2Var.d = null;
                    }
                    TextureView textureView = an2Var.e;
                    if (textureView != null) {
                        ol.C2(textureView);
                        an2Var.e = null;
                    }
                    an2Var.f = false;
                    bn2Var.n.remove(an2Var);
                }
                bn2Var.invalidate();
                return;
            case 2:
                so2 so2Var = (so2) obj;
                so2Var.h = 1.0f;
                so2Var.invalidate();
                return;
            case 3:
                a03 a03Var = (a03) obj;
                a03Var.l = 1.0f;
                a03Var.o = null;
                a03Var.p = null;
                a03Var.q = null;
                View view = a03Var.G;
                if (view != null) {
                    if (a03Var.h == 0 && a03Var.F) {
                        view.setVisibility(8);
                    }
                    a03Var.G.invalidate();
                }
                a03Var.c = -1;
                return;
            case 4:
                ((CropAreaView) obj).d0 = null;
                return;
            case 5:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            case 6:
                AnimatorSet[] animatorSetArr2 = ((m83) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 7:
                xh3 xh3Var = (xh3) obj;
                zh3 zh3Var = xh3Var.n;
                zh3Var.h = null;
                boolean z2 = zh3Var.s;
                yh3[] yh3VarArr = zh3Var.f;
                if (z2) {
                    yh3VarArr[1].setVisibility(8);
                } else {
                    yh3 yh3Var = yh3VarArr[0];
                    yh3VarArr[0] = yh3VarArr[1];
                    yh3VarArr[1] = yh3Var;
                    yh3Var.setVisibility(8);
                    if (zh3Var.f[0].f == zh3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zh3Var.x = z;
                    zh3Var.e.i(1.0f, zh3Var.f[0].f);
                }
                zh3Var.n = false;
                xh3Var.c = false;
                xh3Var.b = false;
                zh3.c0(zh3Var).setEnabled(true);
                zh3Var.e.setEnabled(true);
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((mi3) obj).P.p = false;
                return;
            case 9:
                sj3 sj3Var = (sj3) obj;
                sj3Var.M.a5(sj3Var.L, 0.0f);
                return;
            case 10:
                rl3 rl3Var = (rl3) obj;
                boolean z3 = rl3Var.H0;
                if (z3) {
                    f = 1.0f;
                }
                rl3Var.I0 = f;
                if (!z3) {
                    rl3Var.F0.setVisibility(8);
                }
                View view2 = rl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 11:
                rl3 rl3Var2 = ((kl3) obj).y0;
                rl3Var2.i3 = null;
                if (!rl3Var2.m3) {
                    ql3[] ql3VarArr = rl3Var2.f0;
                    ql3 ql3Var = ql3VarArr[0];
                    ql3 ql3Var2 = ql3VarArr[1];
                    ql3VarArr[0] = ql3Var2;
                    ql3VarArr[1] = ql3Var;
                    rl3Var2.A0.j(1.0f, ql3Var2.h);
                    rl3Var2.p5(false);
                    rl3Var2.F5(-1, true);
                    rl3Var2.f0[0].d.getClass();
                    rl3Var2.f0[1].d.getClass();
                }
                rl3Var2.f0[1].setVisibility(8);
                rl3Var2.j5(true);
                rl3Var2.j3 = false;
                rl3Var2.p3 = false;
                rl3.i1(rl3Var2).setEnabled(true);
                rl3Var2.A0.setEnabled(true);
                rl3Var2.M2(rl3Var2.f0[0]);
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((nl3) obj).setScrollEnabled(true);
                return;
            case 13:
                int i = wn3.L;
                ((wn3) ((vn3) obj).b).c();
                return;
            case 14:
                wn3 wn3Var = (wn3) obj;
                wn3Var.d = null;
                wn3Var.e();
                return;
            case 15:
                cp3 cp3Var = (cp3) obj;
                if (cp3Var.G0 <= 0.0f && (tu1Var = cp3Var.F0) != null && cp3Var.H0 == animator) {
                    tu1Var.t0(cp3Var.I0);
                    cp3Var.F0 = null;
                    return;
                }
                return;
            case 16:
                nw3 nw3Var = (nw3) obj;
                nw3Var.O = false;
                nw3Var.d.setTranslationY(0.0f);
                nw3Var.d.setAlpha(0.0f);
                nw3Var.c();
                nw3Var.V = 0.0f;
                nw3Var.k();
                return;
            case 17:
                ((ix3) obj).a.E1 = false;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((h04) obj).d = null;
                return;
            case 19:
                ((r44) obj).a0 = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((a44) obj).n = null;
                return;
            case 21:
                j54 j54Var = (j54) obj;
                if (j54Var.w == animator) {
                    j54Var.w = null;
                    return;
                }
                return;
            case 22:
                sg4 sg4Var = (sg4) obj;
                FrameLayout frameLayout = sg4Var.b;
                y81 y81Var = (y81) sg4Var.c;
                if (y81Var.getParent() != null) {
                    frameLayout.removeView(y81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) sg4Var.d);
                return;
            case 23:
                ((xi4) obj).a();
                return;
            case 24:
                dq4 dq4Var = (dq4) obj;
                dq4Var.w = 1.0f;
                dq4Var.invalidate();
                return;
            case 25:
                super.onAnimationEnd(animator);
                zv4 zv4Var = ((uv4) obj).b;
                zv4Var.b.d = 0.0f;
                zv4Var.e0 = null;
                zv4Var.j(zv4Var.M);
                return;
            case 26:
                rw4 rw4Var = (rw4) ((zm0) obj).c;
                rw4Var.G.setVisibility(8);
                rw4Var.d.setVisibility(8);
                return;
            case 27:
                ((mz4) obj).b.r1.setVisibility(8);
                return;
            case 28:
                dd5 dd5Var = ((gc5) obj).o;
                dd5 dd5Var2 = dd5.o5;
                dd5Var.M0();
                dd5Var.b.invalidate();
                dd5Var.F1.invalidate();
                if (dd5Var.h2) {
                    dd5Var.h2 = false;
                    dd5Var.y0(true);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                tc5 tc5Var = (tc5) obj;
                tc5Var.G = null;
                dd5 dd5Var3 = tc5Var.L;
                dd5Var3.F1.invalidate();
                dd5Var3.P3.invalidate();
                dd5Var3.b.invalidate();
                dd5Var3.A1();
                tc5Var.H.clear();
                tc5Var.I.clear();
                return;
        }
    }
}
