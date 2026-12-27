package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class qi2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public qi2(w62 w62Var, ap9 ap9Var) {
        this.a = (byte) 1;
        this.b = w62Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        iw1 iw1Var;
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                pud pudVar = (pud) obj;
                pudVar.c = null;
                pudVar.a.setShader(null);
                pudVar.n = null;
                pudVar.r = null;
                pudVar.setImageDrawable(null);
                an.F2(pudVar);
                return;
            case 1:
                w62 w62Var = (w62) obj;
                it4 it4Var = w62Var.b;
                it4Var.setAlpha(1.0f);
                ap9.w0(it4Var);
                ((hk2) w62Var.d).c.removeView(it4Var);
                return;
            case 2:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.K = null;
                    return;
                }
                return;
            case 3:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.E = null;
                    return;
                }
                return;
            case 4:
                sp2 sp2Var = (sp2) obj;
                sp2Var.l = 1.0f;
                tp2 tp2Var = sp2Var.p;
                if (tp2Var.n.contains(sp2Var)) {
                    sp2Var.c.J();
                    rp2 rp2Var = sp2Var.d;
                    if (rp2Var != null) {
                        rp2Var.pause();
                        sp2Var.d.release(null);
                        sp2Var.d = null;
                    }
                    TextureView textureView = sp2Var.e;
                    if (textureView != null) {
                        an.F2(textureView);
                        sp2Var.e = null;
                    }
                    sp2Var.f = false;
                    tp2Var.n.remove(sp2Var);
                }
                tp2Var.invalidate();
                return;
            case 5:
                nr2 nr2Var = (nr2) obj;
                nr2Var.h = 1.0f;
                nr2Var.invalidate();
                return;
            case 6:
                t23 t23Var = (t23) obj;
                t23Var.k = 1.0f;
                t23Var.n = null;
                t23Var.o = null;
                t23Var.p = null;
                View view = t23Var.F;
                if (view != null) {
                    if (t23Var.g == 0 && t23Var.E) {
                        view.setVisibility(8);
                    }
                    t23Var.F.invalidate();
                }
                t23Var.c = -1;
                return;
            case 7:
                ((CropAreaView) obj).g0 = null;
                return;
            case 8:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            case 9:
                AnimatorSet[] animatorSetArr2 = ((kb3) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 10:
                gm3 gm3Var = (gm3) obj;
                im3 im3Var = gm3Var.n;
                im3Var.h = null;
                boolean z2 = im3Var.s;
                hm3[] hm3VarArr = im3Var.f;
                if (z2) {
                    hm3VarArr[1].setVisibility(8);
                } else {
                    hm3 hm3Var = hm3VarArr[0];
                    hm3VarArr[0] = hm3VarArr[1];
                    hm3VarArr[1] = hm3Var;
                    hm3Var.setVisibility(8);
                    if (im3Var.f[0].f == im3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    im3Var.x = z;
                    im3Var.e.j(1.0f, im3Var.f[0].f);
                }
                im3Var.n = false;
                gm3Var.c = false;
                gm3Var.b = false;
                im3.k0(im3Var).setEnabled(true);
                im3Var.e.setEnabled(true);
                return;
            case 11:
                super.onAnimationEnd(animator);
                ((wm3) obj).S.p = false;
                return;
            case 12:
                ao3 ao3Var = (ao3) obj;
                ao3Var.M.i5(ao3Var.L, 0.0f);
                return;
            case 13:
                zp3 zp3Var = (zp3) obj;
                boolean z3 = zp3Var.K0;
                if (z3) {
                    f = 1.0f;
                }
                zp3Var.L0 = f;
                if (!z3) {
                    zp3Var.I0.setVisibility(8);
                }
                View view2 = zp3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 14:
                zp3 zp3Var2 = ((sp3) obj).i0;
                zp3Var2.l3 = null;
                if (!zp3Var2.p3) {
                    yp3[] yp3VarArr = zp3Var2.i0;
                    yp3 yp3Var = yp3VarArr[0];
                    yp3 yp3Var2 = yp3VarArr[1];
                    yp3VarArr[0] = yp3Var2;
                    yp3VarArr[1] = yp3Var;
                    zp3Var2.D0.j(1.0f, yp3Var2.h);
                    zp3Var2.x5(false);
                    zp3Var2.N5(-1, true);
                    zp3Var2.i0[0].d.getClass();
                    zp3Var2.i0[1].d.getClass();
                }
                zp3Var2.i0[1].setVisibility(8);
                zp3Var2.r5(true);
                zp3Var2.m3 = false;
                zp3Var2.s3 = false;
                zp3.o1(zp3Var2).setEnabled(true);
                zp3Var2.D0.setEnabled(true);
                zp3Var2.T2(zp3Var2.i0[0]);
                return;
            case 15:
                super.onAnimationEnd(animator);
                ((vp3) obj).setScrollEnabled(true);
                return;
            case 16:
                int i2 = es3.O;
                ((es3) ((ds3) obj).b).c();
                return;
            case 17:
                es3 es3Var = (es3) obj;
                es3Var.d = null;
                es3Var.e();
                return;
            case 18:
                nt3 nt3Var = (nt3) obj;
                if (nt3Var.J0 <= 0.0f && (iw1Var = nt3Var.I0) != null && nt3Var.K0 == animator) {
                    iw1Var.v0(nt3Var.L0);
                    nt3Var.I0 = null;
                    return;
                }
                return;
            case 19:
                b14 b14Var = (b14) obj;
                b14Var.R = false;
                b14Var.d.setTranslationY(0.0f);
                b14Var.d.setAlpha(0.0f);
                b14Var.c();
                b14Var.b0 = 0.0f;
                b14Var.k();
                return;
            case 20:
                ((e24) obj).a.H1 = false;
                return;
            case 21:
                super.onAnimationEnd(animator);
                ((b54) obj).b = null;
                return;
            case 22:
                ((j94) obj).d0 = null;
                return;
            case 23:
                super.onAnimationEnd(animator);
                ((s84) obj).h = null;
                return;
            case 24:
                ba4 ba4Var = (ba4) obj;
                if (ba4Var.w == animator) {
                    ba4Var.w = null;
                    return;
                }
                return;
            case 25:
                qh4 qh4Var = (qh4) obj;
                if (qh4Var.q0 == animator) {
                    qh4Var.q0 = null;
                    qh4Var.p0 = 1.0f;
                    qh4Var.A0 = false;
                    qh4Var.D0 = false;
                    qh4Var.w();
                    qh4Var.requestLayout();
                    qh4Var.invalidate();
                    return;
                }
                return;
            case 26:
                ((e34) obj).run();
                return;
            case 27:
                fi4 fi4Var = (fi4) ((yh4) obj).d;
                fi4Var.K = -1;
                fi4Var.L = 1.0f;
                while (i < fi4Var.getChildCount()) {
                    fi4Var.getChildAt(i).setAlpha(1.0f);
                    fi4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                fi4Var.requestLayout();
                return;
            case 28:
                fi4 fi4Var2 = (fi4) obj;
                fi4Var2.K = -1;
                fi4Var2.L = 1.0f;
                ArrayList arrayList = fi4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((ai4) obj2).setAlpha(1.0f);
                }
                fi4Var2.requestLayout();
                return;
            default:
                mm4 mm4Var = (mm4) obj;
                FrameLayout frameLayout = mm4Var.b;
                ya1 ya1Var = (ya1) mm4Var.c;
                if (ya1Var.getParent() != null) {
                    frameLayout.removeView(ya1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) mm4Var.d);
                return;
        }
    }

    public qi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
