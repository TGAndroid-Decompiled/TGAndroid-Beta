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
public final class qf2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public qf2(v32 v32Var, cc9 cc9Var) {
        this.a = (byte) 0;
        this.b = v32Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        wt1 wt1Var;
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                v32 v32Var = (v32) obj;
                zm4 zm4Var = v32Var.b;
                zm4Var.setAlpha(1.0f);
                cc9.w0(zm4Var);
                ((ig2) v32Var.d).c.removeView(zm4Var);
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
                ql2 ql2Var = (ql2) obj;
                ql2Var.l = 1.0f;
                rl2 rl2Var = ql2Var.p;
                if (rl2Var.n.contains(ql2Var)) {
                    ql2Var.c.J();
                    bx bxVar = ql2Var.d;
                    if (bxVar != null) {
                        bxVar.pause();
                        ql2Var.d.release(null);
                        ql2Var.d = null;
                    }
                    TextureView textureView = ql2Var.e;
                    if (textureView != null) {
                        pm.F2(textureView);
                        ql2Var.e = null;
                    }
                    ql2Var.f = false;
                    rl2Var.n.remove(ql2Var);
                }
                rl2Var.invalidate();
                return;
            case 4:
                ln2 ln2Var = (ln2) obj;
                ln2Var.h = 1.0f;
                ln2Var.invalidate();
                return;
            case 5:
                ly2 ly2Var = (ly2) obj;
                ly2Var.k = 1.0f;
                ly2Var.n = null;
                ly2Var.o = null;
                ly2Var.p = null;
                View view = ly2Var.F;
                if (view != null) {
                    if (ly2Var.g == 0 && ly2Var.E) {
                        view.setVisibility(8);
                    }
                    ly2Var.F.invalidate();
                }
                ly2Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((z63) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 9:
                sh3 sh3Var = (sh3) obj;
                uh3 uh3Var = sh3Var.n;
                uh3Var.h = null;
                boolean z2 = uh3Var.s;
                th3[] th3VarArr = uh3Var.f;
                if (z2) {
                    th3VarArr[1].setVisibility(8);
                } else {
                    th3 th3Var = th3VarArr[0];
                    th3VarArr[0] = th3VarArr[1];
                    th3VarArr[1] = th3Var;
                    th3Var.setVisibility(8);
                    if (uh3Var.f[0].f == uh3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uh3Var.x = z;
                    uh3Var.e.j(1.0f, uh3Var.f[0].f);
                }
                uh3Var.n = false;
                sh3Var.c = false;
                sh3Var.b = false;
                uh3.j0(uh3Var).setEnabled(true);
                uh3Var.e.setEnabled(true);
                return;
            case 10:
                super.onAnimationEnd(animator);
                ((ii3) obj).S.p = false;
                return;
            case 11:
                mj3 mj3Var = (mj3) obj;
                mj3Var.M.j5(mj3Var.L, 0.0f);
                return;
            case 12:
                jl3 jl3Var = (jl3) obj;
                boolean z3 = jl3Var.K0;
                if (z3) {
                    f = 1.0f;
                }
                jl3Var.L0 = f;
                if (!z3) {
                    jl3Var.I0.setVisibility(8);
                }
                View view2 = jl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                jl3 jl3Var2 = ((cl3) obj).i0;
                jl3Var2.l3 = null;
                if (!jl3Var2.p3) {
                    il3[] il3VarArr = jl3Var2.i0;
                    il3 il3Var = il3VarArr[0];
                    il3 il3Var2 = il3VarArr[1];
                    il3VarArr[0] = il3Var2;
                    il3VarArr[1] = il3Var;
                    jl3Var2.D0.j(1.0f, il3Var2.h);
                    jl3Var2.z5(false);
                    jl3Var2.P5(-1, true);
                    jl3Var2.i0[0].d.getClass();
                    jl3Var2.i0[1].d.getClass();
                }
                jl3Var2.i0[1].setVisibility(8);
                jl3Var2.s5(true);
                jl3Var2.m3 = false;
                jl3Var2.s3 = false;
                jl3.o1(jl3Var2).setEnabled(true);
                jl3Var2.D0.setEnabled(true);
                jl3Var2.T2(jl3Var2.i0[0]);
                return;
            case 14:
                super.onAnimationEnd(animator);
                ((fl3) obj).setScrollEnabled(true);
                return;
            case 15:
                int i2 = on3.O;
                ((on3) ((nn3) obj).b).c();
                return;
            case 16:
                on3 on3Var = (on3) obj;
                on3Var.d = null;
                on3Var.e();
                return;
            case 17:
                xo3 xo3Var = (xo3) obj;
                if (xo3Var.J0 <= 0.0f && (wt1Var = xo3Var.I0) != null && xo3Var.K0 == animator) {
                    wt1Var.v0(xo3Var.L0);
                    xo3Var.I0 = null;
                    return;
                }
                return;
            case 18:
                jw3 jw3Var = (jw3) obj;
                jw3Var.R = false;
                jw3Var.d.setTranslationY(0.0f);
                jw3Var.d.setAlpha(0.0f);
                jw3Var.c();
                jw3Var.b0 = 0.0f;
                jw3Var.k();
                return;
            case 19:
                ((mx3) obj).a.H1 = false;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((f04) obj).b = null;
                return;
            case 21:
                ((w34) obj).d0 = null;
                return;
            case 22:
                super.onAnimationEnd(animator);
                ((h34) obj).h = null;
                return;
            case 23:
                o44 o44Var = (o44) obj;
                if (o44Var.w == animator) {
                    o44Var.w = null;
                    return;
                }
                return;
            case 24:
                ua4 ua4Var = (ua4) obj;
                xp8 xp8Var = ua4Var.n;
                TextView textView = ua4Var.h;
                w09 w09Var = ua4Var.f;
                if (ua4Var.x) {
                    w09Var.setVisibility(4);
                    textView.setVisibility(4);
                    xp8Var.setVisibility(0);
                    return;
                }
                if (ua4Var.w) {
                    w09Var.setVisibility(4);
                } else {
                    textView.setVisibility(4);
                }
                xp8Var.setVisibility(8);
                return;
            case 25:
                xa4 xa4Var = (xa4) obj;
                if (xa4Var.r) {
                    xa4Var.d.setVisibility(4);
                    return;
                } else {
                    xa4Var.e.setVisibility(4);
                    return;
                }
            case 26:
                xb4 xb4Var = (xb4) obj;
                if (xb4Var.q0 == animator) {
                    xb4Var.q0 = null;
                    xb4Var.p0 = 1.0f;
                    xb4Var.A0 = false;
                    xb4Var.D0 = false;
                    xb4Var.w();
                    xb4Var.requestLayout();
                    xb4Var.invalidate();
                    return;
                }
                return;
            case 27:
                ((ly3) obj).run();
                return;
            case 28:
                mc4 mc4Var = (mc4) ((fc4) obj).d;
                mc4Var.K = -1;
                mc4Var.L = 1.0f;
                while (i < mc4Var.getChildCount()) {
                    mc4Var.getChildAt(i).setAlpha(1.0f);
                    mc4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                mc4Var.requestLayout();
                return;
            default:
                mc4 mc4Var2 = (mc4) obj;
                mc4Var2.K = -1;
                mc4Var2.L = 1.0f;
                ArrayList arrayList = mc4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((hc4) obj2).setAlpha(1.0f);
                }
                mc4Var2.requestLayout();
                return;
        }
    }

    public qf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
