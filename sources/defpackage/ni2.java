package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class ni2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ni2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        a aVar;
        zu1 zu1Var;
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
                jn2 jn2Var = (jn2) obj;
                jn2Var.l = 1.0f;
                kn2 kn2Var = jn2Var.p;
                if (kn2Var.n.contains(jn2Var)) {
                    jn2Var.c.K();
                    in2 in2Var = jn2Var.d;
                    if (in2Var != null) {
                        in2Var.pause();
                        jn2Var.d.release(null);
                        jn2Var.d = null;
                    }
                    TextureView textureView = jn2Var.e;
                    if (textureView != null) {
                        am.E2(textureView);
                        jn2Var.e = null;
                    }
                    jn2Var.f = false;
                    kn2Var.n.remove(jn2Var);
                }
                kn2Var.invalidate();
                return;
            case 2:
                cp2 cp2Var = (cp2) obj;
                cp2Var.h = 1.0f;
                cp2Var.invalidate();
                return;
            case 3:
                h03 h03Var = (h03) obj;
                h03Var.l = 1.0f;
                h03Var.o = null;
                h03Var.p = null;
                h03Var.q = null;
                View view = h03Var.G;
                if (view != null) {
                    if (h03Var.h == 0 && h03Var.F) {
                        view.setVisibility(8);
                    }
                    h03Var.G.invalidate();
                }
                h03Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((u83) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 7:
                ii3 ii3Var = (ii3) obj;
                ki3 ki3Var = ii3Var.n;
                ki3Var.h = null;
                boolean z2 = ki3Var.s;
                ji3[] ji3VarArr = ki3Var.f;
                if (z2) {
                    ji3VarArr[1].setVisibility(8);
                } else {
                    ji3 ji3Var = ji3VarArr[0];
                    ji3VarArr[0] = ji3VarArr[1];
                    ji3VarArr[1] = ji3Var;
                    ji3Var.setVisibility(8);
                    if (ki3Var.f[0].f == ki3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ki3Var.x = z;
                    ki3Var.e.j(1.0f, ki3Var.f[0].f);
                }
                ki3Var.n = false;
                ii3Var.c = false;
                ii3Var.b = false;
                ki3.d0(ki3Var).setEnabled(true);
                ki3Var.e.setEnabled(true);
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((xi3) obj).P.p = false;
                return;
            case 9:
                bk3 bk3Var = (bk3) obj;
                bk3Var.M.b5(bk3Var.L, 0.0f);
                return;
            case 10:
                am3 am3Var = (am3) obj;
                boolean z3 = am3Var.H0;
                if (z3) {
                    f = 1.0f;
                }
                am3Var.I0 = f;
                if (!z3) {
                    am3Var.F0.setVisibility(8);
                }
                View view2 = am3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 11:
                am3 am3Var2 = ((tl3) obj).e0;
                am3Var2.i3 = null;
                if (!am3Var2.m3) {
                    zl3[] zl3VarArr = am3Var2.f0;
                    zl3 zl3Var = zl3VarArr[0];
                    zl3 zl3Var2 = zl3VarArr[1];
                    zl3VarArr[0] = zl3Var2;
                    zl3VarArr[1] = zl3Var;
                    am3Var2.A0.j(1.0f, zl3Var2.h);
                    am3Var2.q5(false);
                    am3Var2.G5(-1, true);
                    am3Var2.f0[0].d.getClass();
                    am3Var2.f0[1].d.getClass();
                }
                am3Var2.f0[1].setVisibility(8);
                am3Var2.k5(true);
                am3Var2.j3 = false;
                am3Var2.p3 = false;
                aVar = ((e) am3Var2).actionBar;
                aVar.setEnabled(true);
                am3Var2.A0.setEnabled(true);
                am3Var2.M2(am3Var2.f0[0]);
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((wl3) obj).setScrollEnabled(true);
                return;
            case 13:
                int i2 = eo3.L;
                ((eo3) ((do3) obj).b).c();
                return;
            case 14:
                eo3 eo3Var = (eo3) obj;
                eo3Var.d = null;
                eo3Var.e();
                return;
            case 15:
                kp3 kp3Var = (kp3) obj;
                if (kp3Var.G0 <= 0.0f && (zu1Var = kp3Var.F0) != null && kp3Var.H0 == animator) {
                    zu1Var.t0(kp3Var.I0);
                    kp3Var.F0 = null;
                    return;
                }
                return;
            case 16:
                vw3 vw3Var = (vw3) obj;
                vw3Var.O = false;
                vw3Var.d.setTranslationY(0.0f);
                vw3Var.d.setAlpha(0.0f);
                vw3Var.c();
                vw3Var.V = 0.0f;
                vw3Var.k();
                return;
            case 17:
                ((qx3) obj).a.E1 = false;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((p04) obj).d = null;
                return;
            case 19:
                ((y44) obj).a0 = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((h44) obj).n = null;
                return;
            case 21:
                q54 q54Var = (q54) obj;
                if (q54Var.w == animator) {
                    q54Var.w = null;
                    return;
                }
                return;
            case 22:
                oc4 oc4Var = (oc4) obj;
                if (oc4Var.m0 == animator) {
                    oc4Var.m0 = null;
                    oc4Var.l0 = 1.0f;
                    oc4Var.w0 = false;
                    oc4Var.z0 = false;
                    oc4Var.w();
                    oc4Var.requestLayout();
                    oc4Var.invalidate();
                    return;
                }
                return;
            case 23:
                ((g04) obj).run();
                return;
            case 24:
                ed4 ed4Var = (ed4) ((xc4) obj).d;
                ed4Var.H = -1;
                ed4Var.I = 1.0f;
                while (i < ed4Var.getChildCount()) {
                    ed4Var.getChildAt(i).setAlpha(1.0f);
                    ed4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                ed4Var.requestLayout();
                return;
            case 25:
                ed4 ed4Var2 = (ed4) obj;
                ed4Var2.H = -1;
                ed4Var2.I = 1.0f;
                ArrayList arrayList = ed4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((zc4) obj2).setAlpha(1.0f);
                }
                ed4Var2.requestLayout();
                return;
            case 26:
                kh4 kh4Var = (kh4) obj;
                FrameLayout frameLayout = kh4Var.b;
                k91 k91Var = (k91) kh4Var.c;
                if (k91Var.getParent() != null) {
                    frameLayout.removeView(k91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((ib) kh4Var.d);
                return;
            case 27:
                ((pj4) obj).a();
                return;
            case 28:
                tq4 tq4Var = (tq4) obj;
                tq4Var.w = 1.0f;
                tq4Var.invalidate();
                return;
            default:
                super.onAnimationEnd(animator);
                rw4 rw4Var = ((mw4) obj).b;
                rw4Var.b.d = 0.0f;
                rw4Var.e0 = null;
                rw4Var.j(rw4Var.M);
                return;
        }
    }
}
