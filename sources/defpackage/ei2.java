package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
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
        int i = 0;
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
                        pl.D2(textureView);
                        an2Var.e = null;
                    }
                    an2Var.f = false;
                    bn2Var.n.remove(an2Var);
                }
                bn2Var.invalidate();
                return;
            case 2:
                to2 to2Var = (to2) obj;
                to2Var.h = 1.0f;
                to2Var.invalidate();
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
                int i2 = wn3.L;
                ((wn3) ((vn3) obj).b).c();
                return;
            case 14:
                wn3 wn3Var = (wn3) obj;
                wn3Var.d = null;
                wn3Var.e();
                return;
            case 15:
                dp3 dp3Var = (dp3) obj;
                if (dp3Var.G0 <= 0.0f && (tu1Var = dp3Var.F0) != null && dp3Var.H0 == animator) {
                    tu1Var.t0(dp3Var.I0);
                    dp3Var.F0 = null;
                    return;
                }
                return;
            case 16:
                pw3 pw3Var = (pw3) obj;
                pw3Var.O = false;
                pw3Var.d.setTranslationY(0.0f);
                pw3Var.d.setAlpha(0.0f);
                pw3Var.c();
                pw3Var.V = 0.0f;
                pw3Var.k();
                return;
            case 17:
                ((kx3) obj).a.E1 = false;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((i04) obj).d = null;
                return;
            case 19:
                ((s44) obj).a0 = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((b44) obj).n = null;
                return;
            case 21:
                k54 k54Var = (k54) obj;
                if (k54Var.w == animator) {
                    k54Var.w = null;
                    return;
                }
                return;
            case 22:
                ic4 ic4Var = (ic4) obj;
                if (ic4Var.m0 == animator) {
                    ic4Var.m0 = null;
                    ic4Var.l0 = 1.0f;
                    ic4Var.w0 = false;
                    ic4Var.z0 = false;
                    ic4Var.w();
                    ic4Var.requestLayout();
                    ic4Var.invalidate();
                    return;
                }
                return;
            case 23:
                ((d24) obj).run();
                return;
            case 24:
                xc4 xc4Var = (xc4) ((qc4) obj).d;
                xc4Var.H = -1;
                xc4Var.I = 1.0f;
                while (i < xc4Var.getChildCount()) {
                    xc4Var.getChildAt(i).setAlpha(1.0f);
                    xc4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                xc4Var.requestLayout();
                return;
            case 25:
                xc4 xc4Var2 = (xc4) obj;
                xc4Var2.H = -1;
                xc4Var2.I = 1.0f;
                ArrayList arrayList = xc4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((sc4) obj2).setAlpha(1.0f);
                }
                xc4Var2.requestLayout();
                return;
            case 26:
                dh4 dh4Var = (dh4) obj;
                FrameLayout frameLayout = dh4Var.b;
                z81 z81Var = (z81) dh4Var.c;
                if (z81Var.getParent() != null) {
                    frameLayout.removeView(z81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) dh4Var.d);
                return;
            case 27:
                ((ij4) obj).a();
                return;
            case 28:
                nq4 nq4Var = (nq4) obj;
                nq4Var.w = 1.0f;
                nq4Var.invalidate();
                return;
            default:
                super.onAnimationEnd(animator);
                jw4 jw4Var = ((ew4) obj).b;
                jw4Var.b.d = 0.0f;
                jw4Var.e0 = null;
                jw4Var.j(jw4Var.M);
                return;
        }
    }
}
