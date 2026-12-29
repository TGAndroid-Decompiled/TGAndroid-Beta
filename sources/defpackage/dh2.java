package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class dh2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public dh2(z42 z42Var, nh9 nh9Var) {
        this.a = (byte) 0;
        this.b = z42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        a aVar;
        uu1 uu1Var;
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                z42 z42Var = (z42) obj;
                lp4 lp4Var = z42Var.b;
                lp4Var.setAlpha(1.0f);
                nh9.w0(lp4Var);
                ((vh2) z42Var.d).c.removeView(lp4Var);
                return;
            case 1:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.K = null;
                    return;
                }
                return;
            case 2:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.E = null;
                    return;
                }
                return;
            case 3:
                en2 en2Var = (en2) obj;
                en2Var.l = 1.0f;
                fn2 fn2Var = en2Var.p;
                if (fn2Var.n.contains(en2Var)) {
                    en2Var.c.J();
                    dn2 dn2Var = en2Var.d;
                    if (dn2Var != null) {
                        dn2Var.pause();
                        en2Var.d.release(null);
                        en2Var.d = null;
                    }
                    TextureView textureView = en2Var.e;
                    if (textureView != null) {
                        nm.F2(textureView);
                        en2Var.e = null;
                    }
                    en2Var.f = false;
                    fn2Var.n.remove(en2Var);
                }
                fn2Var.invalidate();
                return;
            case 4:
                zo2 zo2Var = (zo2) obj;
                zo2Var.h = 1.0f;
                zo2Var.invalidate();
                return;
            case 5:
                a03 a03Var = (a03) obj;
                a03Var.k = 1.0f;
                a03Var.n = null;
                a03Var.o = null;
                a03Var.p = null;
                View view = a03Var.F;
                if (view != null) {
                    if (a03Var.g == 0 && a03Var.E) {
                        view.setVisibility(8);
                    }
                    a03Var.F.invalidate();
                }
                a03Var.c = -1;
                return;
            case 6:
                ((CropAreaView) obj).g0 = null;
                return;
            case 7:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            case 8:
                AnimatorSet[] animatorSetArr2 = ((o83) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 9:
                jj3 jj3Var = (jj3) obj;
                lj3 lj3Var = jj3Var.n;
                lj3Var.h = null;
                boolean z2 = lj3Var.s;
                kj3[] kj3VarArr = lj3Var.f;
                if (z2) {
                    kj3VarArr[1].setVisibility(8);
                } else {
                    kj3 kj3Var = kj3VarArr[0];
                    kj3VarArr[0] = kj3VarArr[1];
                    kj3VarArr[1] = kj3Var;
                    kj3Var.setVisibility(8);
                    if (lj3Var.f[0].f == lj3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lj3Var.x = z;
                    lj3Var.e.j(1.0f, lj3Var.f[0].f);
                }
                lj3Var.n = false;
                jj3Var.c = false;
                jj3Var.b = false;
                lj3.k0(lj3Var).setEnabled(true);
                lj3Var.e.setEnabled(true);
                return;
            case 10:
                super.onAnimationEnd(animator);
                ((zj3) obj).S.p = false;
                return;
            case 11:
                dl3 dl3Var = (dl3) obj;
                dl3Var.M.i5(dl3Var.L, 0.0f);
                return;
            case 12:
                an3 an3Var = (an3) obj;
                boolean z3 = an3Var.K0;
                if (z3) {
                    f = 1.0f;
                }
                an3Var.L0 = f;
                if (!z3) {
                    an3Var.I0.setVisibility(8);
                }
                View view2 = an3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                an3 an3Var2 = ((tm3) obj).i0;
                an3Var2.l3 = null;
                if (!an3Var2.p3) {
                    zm3[] zm3VarArr = an3Var2.i0;
                    zm3 zm3Var = zm3VarArr[0];
                    zm3 zm3Var2 = zm3VarArr[1];
                    zm3VarArr[0] = zm3Var2;
                    zm3VarArr[1] = zm3Var;
                    an3Var2.D0.j(1.0f, zm3Var2.h);
                    an3Var2.x5(false);
                    an3Var2.N5(-1, true);
                    an3Var2.i0[0].d.getClass();
                    an3Var2.i0[1].d.getClass();
                }
                an3Var2.i0[1].setVisibility(8);
                an3Var2.r5(true);
                an3Var2.m3 = false;
                an3Var2.s3 = false;
                aVar = ((e) an3Var2).actionBar;
                aVar.setEnabled(true);
                an3Var2.D0.setEnabled(true);
                an3Var2.T2(an3Var2.i0[0]);
                return;
            case 14:
                super.onAnimationEnd(animator);
                ((wm3) obj).setScrollEnabled(true);
                return;
            case 15:
                int i2 = ep3.O;
                ((ep3) ((dp3) obj).b).c();
                return;
            case 16:
                ep3 ep3Var = (ep3) obj;
                ep3Var.d = null;
                ep3Var.e();
                return;
            case 17:
                nq3 nq3Var = (nq3) obj;
                if (nq3Var.J0 <= 0.0f && (uu1Var = nq3Var.I0) != null && nq3Var.K0 == animator) {
                    uu1Var.v0(nq3Var.L0);
                    nq3Var.I0 = null;
                    return;
                }
                return;
            case 18:
                ay3 ay3Var = (ay3) obj;
                ay3Var.R = false;
                ay3Var.d.setTranslationY(0.0f);
                ay3Var.d.setAlpha(0.0f);
                ay3Var.c();
                ay3Var.b0 = 0.0f;
                ay3Var.k();
                return;
            case 19:
                ((ez3) obj).a.H1 = false;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((y14) obj).b = null;
                return;
            case 21:
                ((u54) obj).d0 = null;
                return;
            case 22:
                super.onAnimationEnd(animator);
                ((e54) obj).h = null;
                return;
            case 23:
                m64 m64Var = (m64) obj;
                if (m64Var.w == animator) {
                    m64Var.w = null;
                    return;
                }
                return;
            case 24:
                vc4 vc4Var = (vc4) obj;
                uu8 uu8Var = vc4Var.n;
                TextView textView = vc4Var.h;
                d69 d69Var = vc4Var.f;
                if (vc4Var.x) {
                    d69Var.setVisibility(4);
                    textView.setVisibility(4);
                    uu8Var.setVisibility(0);
                    return;
                }
                if (vc4Var.w) {
                    d69Var.setVisibility(4);
                } else {
                    textView.setVisibility(4);
                }
                uu8Var.setVisibility(8);
                return;
            case 25:
                yc4 yc4Var = (yc4) obj;
                if (yc4Var.r) {
                    yc4Var.d.setVisibility(4);
                    return;
                } else {
                    yc4Var.e.setVisibility(4);
                    return;
                }
            case 26:
                yd4 yd4Var = (yd4) obj;
                if (yd4Var.q0 == animator) {
                    yd4Var.q0 = null;
                    yd4Var.p0 = 1.0f;
                    yd4Var.A0 = false;
                    yd4Var.D0 = false;
                    yd4Var.w();
                    yd4Var.requestLayout();
                    yd4Var.invalidate();
                    return;
                }
                return;
            case 27:
                ((c04) obj).run();
                return;
            case 28:
                ne4 ne4Var = (ne4) ((ge4) obj).d;
                ne4Var.K = -1;
                ne4Var.L = 1.0f;
                while (i < ne4Var.getChildCount()) {
                    ne4Var.getChildAt(i).setAlpha(1.0f);
                    ne4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                ne4Var.requestLayout();
                return;
            default:
                ne4 ne4Var2 = (ne4) obj;
                ne4Var2.K = -1;
                ne4Var2.L = 1.0f;
                ArrayList arrayList = ne4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((ie4) obj2).setAlpha(1.0f);
                }
                ne4Var2.requestLayout();
                return;
        }
    }

    public dh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
