package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class ch2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ch2(y42 y42Var, vf9 vf9Var) {
        this.a = (byte) 0;
        this.b = y42Var;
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
                y42 y42Var = (y42) obj;
                kp4 kp4Var = y42Var.b;
                kp4Var.setAlpha(1.0f);
                vf9.w0(kp4Var);
                ((uh2) y42Var.d).c.removeView(kp4Var);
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
                dn2 dn2Var = (dn2) obj;
                dn2Var.l = 1.0f;
                en2 en2Var = dn2Var.p;
                if (en2Var.n.contains(dn2Var)) {
                    dn2Var.c.J();
                    cn2 cn2Var = dn2Var.d;
                    if (cn2Var != null) {
                        cn2Var.pause();
                        dn2Var.d.release(null);
                        dn2Var.d = null;
                    }
                    TextureView textureView = dn2Var.e;
                    if (textureView != null) {
                        nm.F2(textureView);
                        dn2Var.e = null;
                    }
                    dn2Var.f = false;
                    en2Var.n.remove(dn2Var);
                }
                en2Var.invalidate();
                return;
            case 4:
                yo2 yo2Var = (yo2) obj;
                yo2Var.h = 1.0f;
                yo2Var.invalidate();
                return;
            case 5:
                yz2 yz2Var = (yz2) obj;
                yz2Var.k = 1.0f;
                yz2Var.n = null;
                yz2Var.o = null;
                yz2Var.p = null;
                View view = yz2Var.F;
                if (view != null) {
                    if (yz2Var.g == 0 && yz2Var.E) {
                        view.setVisibility(8);
                    }
                    yz2Var.F.invalidate();
                }
                yz2Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((n83) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 9:
                ij3 ij3Var = (ij3) obj;
                kj3 kj3Var = ij3Var.n;
                kj3Var.h = null;
                boolean z2 = kj3Var.s;
                jj3[] jj3VarArr = kj3Var.f;
                if (z2) {
                    jj3VarArr[1].setVisibility(8);
                } else {
                    jj3 jj3Var = jj3VarArr[0];
                    jj3VarArr[0] = jj3VarArr[1];
                    jj3VarArr[1] = jj3Var;
                    jj3Var.setVisibility(8);
                    if (kj3Var.f[0].f == kj3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kj3Var.x = z;
                    kj3Var.e.j(1.0f, kj3Var.f[0].f);
                }
                kj3Var.n = false;
                ij3Var.c = false;
                ij3Var.b = false;
                kj3.k0(kj3Var).setEnabled(true);
                kj3Var.e.setEnabled(true);
                return;
            case 10:
                super.onAnimationEnd(animator);
                ((yj3) obj).S.p = false;
                return;
            case 11:
                cl3 cl3Var = (cl3) obj;
                cl3Var.M.i5(cl3Var.L, 0.0f);
                return;
            case 12:
                zm3 zm3Var = (zm3) obj;
                boolean z3 = zm3Var.K0;
                if (z3) {
                    f = 1.0f;
                }
                zm3Var.L0 = f;
                if (!z3) {
                    zm3Var.I0.setVisibility(8);
                }
                View view2 = zm3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                zm3 zm3Var2 = ((sm3) obj).i0;
                zm3Var2.l3 = null;
                if (!zm3Var2.p3) {
                    ym3[] ym3VarArr = zm3Var2.i0;
                    ym3 ym3Var = ym3VarArr[0];
                    ym3 ym3Var2 = ym3VarArr[1];
                    ym3VarArr[0] = ym3Var2;
                    ym3VarArr[1] = ym3Var;
                    zm3Var2.D0.j(1.0f, ym3Var2.h);
                    zm3Var2.x5(false);
                    zm3Var2.N5(-1, true);
                    zm3Var2.i0[0].d.getClass();
                    zm3Var2.i0[1].d.getClass();
                }
                zm3Var2.i0[1].setVisibility(8);
                zm3Var2.r5(true);
                zm3Var2.m3 = false;
                zm3Var2.s3 = false;
                zm3.o1(zm3Var2).setEnabled(true);
                zm3Var2.D0.setEnabled(true);
                zm3Var2.T2(zm3Var2.i0[0]);
                return;
            case 14:
                super.onAnimationEnd(animator);
                ((vm3) obj).setScrollEnabled(true);
                return;
            case 15:
                int i2 = dp3.O;
                ((dp3) ((cp3) obj).b).c();
                return;
            case 16:
                dp3 dp3Var = (dp3) obj;
                dp3Var.d = null;
                dp3Var.e();
                return;
            case 17:
                mq3 mq3Var = (mq3) obj;
                if (mq3Var.J0 <= 0.0f && (tu1Var = mq3Var.I0) != null && mq3Var.K0 == animator) {
                    tu1Var.v0(mq3Var.L0);
                    mq3Var.I0 = null;
                    return;
                }
                return;
            case 18:
                zx3 zx3Var = (zx3) obj;
                zx3Var.R = false;
                zx3Var.d.setTranslationY(0.0f);
                zx3Var.d.setAlpha(0.0f);
                zx3Var.c();
                zx3Var.b0 = 0.0f;
                zx3Var.k();
                return;
            case 19:
                ((dz3) obj).a.H1 = false;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((x14) obj).b = null;
                return;
            case 21:
                ((t54) obj).d0 = null;
                return;
            case 22:
                super.onAnimationEnd(animator);
                ((d54) obj).h = null;
                return;
            case 23:
                l64 l64Var = (l64) obj;
                if (l64Var.w == animator) {
                    l64Var.w = null;
                    return;
                }
                return;
            case 24:
                uc4 uc4Var = (uc4) obj;
                ct8 ct8Var = uc4Var.n;
                TextView textView = uc4Var.h;
                l49 l49Var = uc4Var.f;
                if (uc4Var.x) {
                    l49Var.setVisibility(4);
                    textView.setVisibility(4);
                    ct8Var.setVisibility(0);
                    return;
                }
                if (uc4Var.w) {
                    l49Var.setVisibility(4);
                } else {
                    textView.setVisibility(4);
                }
                ct8Var.setVisibility(8);
                return;
            case 25:
                xc4 xc4Var = (xc4) obj;
                if (xc4Var.r) {
                    xc4Var.d.setVisibility(4);
                    return;
                } else {
                    xc4Var.e.setVisibility(4);
                    return;
                }
            case 26:
                xd4 xd4Var = (xd4) obj;
                if (xd4Var.q0 == animator) {
                    xd4Var.q0 = null;
                    xd4Var.p0 = 1.0f;
                    xd4Var.A0 = false;
                    xd4Var.D0 = false;
                    xd4Var.w();
                    xd4Var.requestLayout();
                    xd4Var.invalidate();
                    return;
                }
                return;
            case 27:
                ((b04) obj).run();
                return;
            case 28:
                me4 me4Var = (me4) ((fe4) obj).d;
                me4Var.K = -1;
                me4Var.L = 1.0f;
                while (i < me4Var.getChildCount()) {
                    me4Var.getChildAt(i).setAlpha(1.0f);
                    me4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                me4Var.requestLayout();
                return;
            default:
                me4 me4Var2 = (me4) obj;
                me4Var2.K = -1;
                me4Var2.L = 1.0f;
                ArrayList arrayList = me4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((he4) obj2).setAlpha(1.0f);
                }
                me4Var2.requestLayout();
                return;
        }
    }

    public ch2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
