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
        cv1 cv1Var;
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
                        bm.E2(textureView);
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
                k03 k03Var = (k03) obj;
                k03Var.l = 1.0f;
                k03Var.o = null;
                k03Var.p = null;
                k03Var.q = null;
                View view = k03Var.G;
                if (view != null) {
                    if (k03Var.h == 0 && k03Var.F) {
                        view.setVisibility(8);
                    }
                    k03Var.G.invalidate();
                }
                k03Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((w83) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 7:
                ji3 ji3Var = (ji3) obj;
                li3 li3Var = ji3Var.n;
                li3Var.h = null;
                boolean z2 = li3Var.s;
                ki3[] ki3VarArr = li3Var.f;
                if (z2) {
                    ki3VarArr[1].setVisibility(8);
                } else {
                    ki3 ki3Var = ki3VarArr[0];
                    ki3VarArr[0] = ki3VarArr[1];
                    ki3VarArr[1] = ki3Var;
                    ki3Var.setVisibility(8);
                    if (li3Var.f[0].f == li3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    li3Var.x = z;
                    li3Var.e.i(1.0f, li3Var.f[0].f);
                }
                li3Var.n = false;
                ji3Var.c = false;
                ji3Var.b = false;
                li3.c0(li3Var).setEnabled(true);
                li3Var.e.setEnabled(true);
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((yi3) obj).P.p = false;
                return;
            case 9:
                ck3 ck3Var = (ck3) obj;
                ck3Var.M.a5(ck3Var.L, 0.0f);
                return;
            case 10:
                bm3 bm3Var = (bm3) obj;
                boolean z3 = bm3Var.H0;
                if (z3) {
                    f = 1.0f;
                }
                bm3Var.I0 = f;
                if (!z3) {
                    bm3Var.F0.setVisibility(8);
                }
                View view2 = bm3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 11:
                bm3 bm3Var2 = ((ul3) obj).e0;
                bm3Var2.i3 = null;
                if (!bm3Var2.m3) {
                    am3[] am3VarArr = bm3Var2.f0;
                    am3 am3Var = am3VarArr[0];
                    am3 am3Var2 = am3VarArr[1];
                    am3VarArr[0] = am3Var2;
                    am3VarArr[1] = am3Var;
                    bm3Var2.A0.j(1.0f, am3Var2.h);
                    bm3Var2.p5(false);
                    bm3Var2.F5(-1, true);
                    bm3Var2.f0[0].d.getClass();
                    bm3Var2.f0[1].d.getClass();
                }
                bm3Var2.f0[1].setVisibility(8);
                bm3Var2.j5(true);
                bm3Var2.j3 = false;
                bm3Var2.p3 = false;
                aVar = ((e) bm3Var2).actionBar;
                aVar.setEnabled(true);
                bm3Var2.A0.setEnabled(true);
                bm3Var2.L2(bm3Var2.f0[0]);
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((xl3) obj).setScrollEnabled(true);
                return;
            case 13:
                int i2 = fo3.L;
                ((fo3) ((eo3) obj).b).c();
                return;
            case 14:
                fo3 fo3Var = (fo3) obj;
                fo3Var.d = null;
                fo3Var.e();
                return;
            case 15:
                lp3 lp3Var = (lp3) obj;
                if (lp3Var.G0 <= 0.0f && (cv1Var = lp3Var.F0) != null && lp3Var.H0 == animator) {
                    cv1Var.t0(lp3Var.I0);
                    lp3Var.F0 = null;
                    return;
                }
                return;
            case 16:
                xw3 xw3Var = (xw3) obj;
                xw3Var.O = false;
                xw3Var.d.setTranslationY(0.0f);
                xw3Var.d.setAlpha(0.0f);
                xw3Var.c();
                xw3Var.V = 0.0f;
                xw3Var.k();
                return;
            case 17:
                ((sx3) obj).a.E1 = false;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((r04) obj).d = null;
                return;
            case 19:
                ((a54) obj).a0 = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((j44) obj).n = null;
                return;
            case 21:
                s54 s54Var = (s54) obj;
                if (s54Var.w == animator) {
                    s54Var.w = null;
                    return;
                }
                return;
            case 22:
                qc4 qc4Var = (qc4) obj;
                if (qc4Var.m0 == animator) {
                    qc4Var.m0 = null;
                    qc4Var.l0 = 1.0f;
                    qc4Var.w0 = false;
                    qc4Var.z0 = false;
                    qc4Var.w();
                    qc4Var.requestLayout();
                    qc4Var.invalidate();
                    return;
                }
                return;
            case 23:
                ((i04) obj).run();
                return;
            case 24:
                fd4 fd4Var = (fd4) ((yc4) obj).d;
                fd4Var.H = -1;
                fd4Var.I = 1.0f;
                while (i < fd4Var.getChildCount()) {
                    fd4Var.getChildAt(i).setAlpha(1.0f);
                    fd4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                fd4Var.requestLayout();
                return;
            case 25:
                fd4 fd4Var2 = (fd4) obj;
                fd4Var2.H = -1;
                fd4Var2.I = 1.0f;
                ArrayList arrayList = fd4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((ad4) obj2).setAlpha(1.0f);
                }
                fd4Var2.requestLayout();
                return;
            case 26:
                lh4 lh4Var = (lh4) obj;
                FrameLayout frameLayout = lh4Var.b;
                k91 k91Var = (k91) lh4Var.c;
                if (k91Var.getParent() != null) {
                    frameLayout.removeView(k91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) lh4Var.d);
                return;
            case 27:
                ((pj4) obj).a();
                return;
            case 28:
                vq4 vq4Var = (vq4) obj;
                vq4Var.w = 1.0f;
                vq4Var.invalidate();
                return;
            default:
                super.onAnimationEnd(animator);
                tw4 tw4Var = ((ow4) obj).b;
                tw4Var.b.d = 0.0f;
                tw4Var.e0 = null;
                tw4Var.j(tw4Var.M);
                return;
        }
    }
}
