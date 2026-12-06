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
public final class ji2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ji2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        yu1 yu1Var;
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
                en2 en2Var = (en2) obj;
                en2Var.l = 1.0f;
                fn2 fn2Var = en2Var.p;
                if (fn2Var.n.contains(en2Var)) {
                    en2Var.c.K();
                    dn2 dn2Var = en2Var.d;
                    if (dn2Var != null) {
                        dn2Var.pause();
                        en2Var.d.release(null);
                        en2Var.d = null;
                    }
                    TextureView textureView = en2Var.e;
                    if (textureView != null) {
                        ul.D2(textureView);
                        en2Var.e = null;
                    }
                    en2Var.f = false;
                    fn2Var.n.remove(en2Var);
                }
                fn2Var.invalidate();
                return;
            case 2:
                xo2 xo2Var = (xo2) obj;
                xo2Var.h = 1.0f;
                xo2Var.invalidate();
                return;
            case 3:
                f03 f03Var = (f03) obj;
                f03Var.l = 1.0f;
                f03Var.o = null;
                f03Var.p = null;
                f03Var.q = null;
                View view = f03Var.G;
                if (view != null) {
                    if (f03Var.h == 0 && f03Var.F) {
                        view.setVisibility(8);
                    }
                    f03Var.G.invalidate();
                }
                f03Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((r83) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 7:
                di3 di3Var = (di3) obj;
                fi3 fi3Var = di3Var.n;
                fi3Var.h = null;
                boolean z2 = fi3Var.s;
                ei3[] ei3VarArr = fi3Var.f;
                if (z2) {
                    ei3VarArr[1].setVisibility(8);
                } else {
                    ei3 ei3Var = ei3VarArr[0];
                    ei3VarArr[0] = ei3VarArr[1];
                    ei3VarArr[1] = ei3Var;
                    ei3Var.setVisibility(8);
                    if (fi3Var.f[0].f == fi3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fi3Var.x = z;
                    fi3Var.e.i(1.0f, fi3Var.f[0].f);
                }
                fi3Var.n = false;
                di3Var.c = false;
                di3Var.b = false;
                fi3.c0(fi3Var).setEnabled(true);
                fi3Var.e.setEnabled(true);
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((si3) obj).P.p = false;
                return;
            case 9:
                yj3 yj3Var = (yj3) obj;
                yj3Var.M.a5(yj3Var.L, 0.0f);
                return;
            case 10:
                xl3 xl3Var = (xl3) obj;
                boolean z3 = xl3Var.H0;
                if (z3) {
                    f = 1.0f;
                }
                xl3Var.I0 = f;
                if (!z3) {
                    xl3Var.F0.setVisibility(8);
                }
                View view2 = xl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 11:
                xl3 xl3Var2 = ((ql3) obj).e0;
                xl3Var2.i3 = null;
                if (!xl3Var2.m3) {
                    wl3[] wl3VarArr = xl3Var2.f0;
                    wl3 wl3Var = wl3VarArr[0];
                    wl3 wl3Var2 = wl3VarArr[1];
                    wl3VarArr[0] = wl3Var2;
                    wl3VarArr[1] = wl3Var;
                    xl3Var2.A0.j(1.0f, wl3Var2.h);
                    xl3Var2.p5(false);
                    xl3Var2.F5(-1, true);
                    xl3Var2.f0[0].d.getClass();
                    xl3Var2.f0[1].d.getClass();
                }
                xl3Var2.f0[1].setVisibility(8);
                xl3Var2.j5(true);
                xl3Var2.j3 = false;
                xl3Var2.p3 = false;
                xl3.g1(xl3Var2).setEnabled(true);
                xl3Var2.A0.setEnabled(true);
                xl3Var2.L2(xl3Var2.f0[0]);
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((tl3) obj).setScrollEnabled(true);
                return;
            case 13:
                int i2 = co3.L;
                ((co3) ((bo3) obj).b).c();
                return;
            case 14:
                co3 co3Var = (co3) obj;
                co3Var.d = null;
                co3Var.e();
                return;
            case 15:
                ip3 ip3Var = (ip3) obj;
                if (ip3Var.G0 <= 0.0f && (yu1Var = ip3Var.F0) != null && ip3Var.H0 == animator) {
                    yu1Var.t0(ip3Var.I0);
                    ip3Var.F0 = null;
                    return;
                }
                return;
            case 16:
                tw3 tw3Var = (tw3) obj;
                tw3Var.O = false;
                tw3Var.d.setTranslationY(0.0f);
                tw3Var.d.setAlpha(0.0f);
                tw3Var.c();
                tw3Var.V = 0.0f;
                tw3Var.k();
                return;
            case 17:
                ((ox3) obj).a.E1 = false;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((m04) obj).d = null;
                return;
            case 19:
                ((w44) obj).a0 = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((f44) obj).n = null;
                return;
            case 21:
                o54 o54Var = (o54) obj;
                if (o54Var.w == animator) {
                    o54Var.w = null;
                    return;
                }
                return;
            case 22:
                mc4 mc4Var = (mc4) obj;
                if (mc4Var.m0 == animator) {
                    mc4Var.m0 = null;
                    mc4Var.l0 = 1.0f;
                    mc4Var.w0 = false;
                    mc4Var.z0 = false;
                    mc4Var.w();
                    mc4Var.requestLayout();
                    mc4Var.invalidate();
                    return;
                }
                return;
            case 23:
                ((h24) obj).run();
                return;
            case 24:
                bd4 bd4Var = (bd4) ((uc4) obj).d;
                bd4Var.H = -1;
                bd4Var.I = 1.0f;
                while (i < bd4Var.getChildCount()) {
                    bd4Var.getChildAt(i).setAlpha(1.0f);
                    bd4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                bd4Var.requestLayout();
                return;
            case 25:
                bd4 bd4Var2 = (bd4) obj;
                bd4Var2.H = -1;
                bd4Var2.I = 1.0f;
                ArrayList arrayList = bd4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((wc4) obj2).setAlpha(1.0f);
                }
                bd4Var2.requestLayout();
                return;
            case 26:
                hh4 hh4Var = (hh4) obj;
                FrameLayout frameLayout = hh4Var.b;
                e91 e91Var = (e91) hh4Var.c;
                if (e91Var.getParent() != null) {
                    frameLayout.removeView(e91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((ib) hh4Var.d);
                return;
            case 27:
                ((lj4) obj).a();
                return;
            case 28:
                pq4 pq4Var = (pq4) obj;
                pq4Var.w = 1.0f;
                pq4Var.invalidate();
                return;
            default:
                super.onAnimationEnd(animator);
                ow4 ow4Var = ((jw4) obj).b;
                ow4Var.b.d = 0.0f;
                ow4Var.e0 = null;
                ow4Var.j(ow4Var.M);
                return;
        }
    }
}
