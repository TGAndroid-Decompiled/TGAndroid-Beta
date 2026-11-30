package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.r;
public final class lb1 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public lb1(w32 w32Var, y99 y99Var) {
        this.a = (byte) 26;
        this.b = w32Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 17:
                ((q52) this.b).a.P = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sb1 sb1Var = ((mb1) obj).d0;
                if (sb1Var.g0 == animator) {
                    sb1Var.g0 = null;
                    sb1Var.f.getEditText().setScrollY(sb1Var.c0);
                    return;
                }
                return;
            case 1:
                yf1 yf1Var = (yf1) ((y) obj).b;
                if (animator.equals(yf1Var.S)) {
                    yf1Var.S = null;
                    return;
                }
                return;
            case 2:
                yf1 yf1Var2 = (yf1) obj;
                if (animator.equals(yf1Var2.S)) {
                    yf1Var2.S = null;
                    return;
                }
                return;
            case 3:
                ((vg1) obj).I.setVisibility(8);
                return;
            case 4:
                yh1 yh1Var = (yh1) obj;
                ih1 ih1Var = yh1Var.n0;
                if (ih1Var != null) {
                    if (ih1Var.getParent() != null) {
                        ((ViewGroup) yh1Var.n0.getParent()).removeView(yh1Var.n0);
                    }
                    yh1Var.n0 = null;
                }
                yh1Var.p0 = null;
                super.onAnimationEnd(animator);
                return;
            case 5:
                fp1 fp1Var = (fp1) obj;
                if (fp1Var.a) {
                    fp1Var.d.setTranslationY(0.0f);
                }
                if (fp1Var.b) {
                    fp1Var.e.setTranslationY(0.0f);
                }
                if (fp1Var.f) {
                    fp1Var.h.setTranslationY(0.0f);
                }
                de0 de0Var = fp1Var.c;
                if (de0Var != null) {
                    de0Var.setTranslationY(0.0f);
                }
                fp1Var.n.W2[1] = null;
                return;
            case 6:
                pr1 pr1Var = (pr1) obj;
                pr1Var.setAnimatedTop(0);
                View view = pr1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    pr1Var.v2.setTranslationY(((1.0f - pr1Var.getTopViewEnterProgress()) * pr1Var.v2.getLayoutParams().height) + pr1Var.I2);
                }
                pr1Var.b8.N9 = null;
                return;
            case 7:
                jt1 jt1Var = (jt1) ((v5) obj).c;
                r rVar = jt1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    jt1Var.c.R.q3.m();
                    jt1Var.c.R.q3.setVisibility(4);
                    return;
                }
                return;
            case 8:
                jt1 jt1Var2 = (jt1) obj;
                lt1 lt1Var = jt1Var2.c;
                ArrayList arrayList = lt1Var.R.F6;
                ec2 ec2Var = jt1Var2.b;
                arrayList.remove(ec2Var);
                View view2 = lt1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    lt1Var.R.A0.invalidate();
                }
                ec2Var.setAlpha(1.0f);
                ec2Var.getTransitionParams().y0 = false;
                return;
            case 9:
                ((ay1) obj).f.c0.setVisibility(8);
                return;
            case 10:
                ((ez1) obj).g0 = 1.0f;
                return;
            case 11:
                ((s12) ((v02) obj).d).t1.setVisibility(8);
                return;
            case 12:
                ((y02) obj).d.u1.setVisibility(8);
                return;
            case 13:
                s12 s12Var = (s12) obj;
                s12Var.W2 = null;
                if (!s12Var.n3) {
                    if (s12Var.U2.getTag() == null && s12Var.N2 == 0 && !s12Var.Q2) {
                        s12Var.X2.setVisibility(4);
                    }
                    s12Var.f3.setVisibility(4);
                    return;
                }
                r7 r7Var = s12Var.b3;
                if (r7Var != null) {
                    r7Var.setVisibility(4);
                    return;
                }
                return;
            case 14:
                ((o22) obj).J.setVisibility(8);
                return;
            case 15:
                super.onAnimationEnd(animator);
                z32 z32Var = (z32) obj;
                z32Var.s.setVisibility(8);
                z32Var.n = (byte) 0;
                n32 n32Var = z32Var.r;
                n32Var.setAlpha(1.0f);
                n32Var.setScaleX(1.0f);
                n32Var.setScaleY(1.0f);
                n32Var.setTranslationX(0.0f);
                n32Var.invalidate();
                return;
            case 16:
                z32 z32Var2 = ((y32) obj).Y;
                if (z32Var2.I.getTag() == null) {
                    z32Var2.I.setVisibility(4);
                }
                z32Var2.J = null;
                return;
            case 17:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((q52) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.P)) {
                    chatAttachAlertPhotoLayout.d0 = true;
                    chatAttachAlertPhotoLayout.P = null;
                    return;
                }
                return;
            case 18:
                h62 h62Var = (h62) obj;
                i62 i62Var = h62Var.Q;
                i62Var.K = null;
                i62Var.L = false;
                h62Var.invalidate();
                return;
            case 19:
                f62 f62Var = (f62) obj;
                f62Var.b.R = true;
                f62Var.O.z.invalidate();
                return;
            case 20:
                ((z82) obj).w.setVisibility(4);
                return;
            case 21:
                s57 s57Var = (s57) obj;
                s57Var.j = false;
                s57Var.i = false;
                return;
            case 22:
                id2 id2Var = (id2) obj;
                id2Var.M = 0.0f;
                id2Var.L = 1.0f;
                yq1 yq1Var = id2Var.b0;
                if (yq1Var != null) {
                    yq1Var.invalidate();
                }
                id2Var.U.invalidate();
                io1 io1Var = id2Var.Z;
                if (io1Var != null) {
                    io1Var.run();
                    id2Var.Z = null;
                    return;
                }
                return;
            case 23:
                fe2 fe2Var = (fe2) obj;
                fe2Var.setVisibility(8);
                de2 de2Var = fe2Var.b;
                if (de2Var != null) {
                    fe2Var.removeView(de2Var);
                    fe2Var.b = null;
                }
                fe2Var.e = null;
                return;
            case 24:
                xe2 xe2Var = (xe2) obj;
                jtb jtbVar = xe2Var.K1;
                if (jtbVar != null) {
                    if (jtbVar.getParent() != null) {
                        ((ViewGroup) xe2Var.K1.getParent()).removeView(xe2Var.K1);
                    }
                    xe2Var.K1 = null;
                }
                xe2Var.M1 = null;
                super.onAnimationEnd(animator);
                return;
            case 25:
                jtb jtbVar2 = (jtb) obj;
                jtbVar2.c = null;
                jtbVar2.a.setShader(null);
                jtbVar2.n = null;
                jtbVar2.r = null;
                jtbVar2.setImageDrawable(null);
                gl.C2(jtbVar2);
                return;
            case 26:
                w32 w32Var = (w32) obj;
                pl4 pl4Var = w32Var.b;
                pl4Var.setAlpha(1.0f);
                y99.w0(pl4Var);
                ((kg2) w32Var.d).c.removeView(pl4Var);
                return;
            case 27:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.H = null;
                    return;
                }
                return;
            case 28:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.C = null;
                    return;
                }
                return;
            default:
                sl2 sl2Var = (sl2) obj;
                sl2Var.l = 1.0f;
                tl2 tl2Var = sl2Var.p;
                if (tl2Var.n.contains(sl2Var)) {
                    sl2Var.c.K();
                    rl2 rl2Var = sl2Var.d;
                    if (rl2Var != null) {
                        rl2Var.pause();
                        sl2Var.d.release(null);
                        sl2Var.d = null;
                    }
                    TextureView textureView = sl2Var.e;
                    if (textureView != null) {
                        gl.C2(textureView);
                        sl2Var.e = null;
                    }
                    sl2Var.f = false;
                    tl2Var.n.remove(sl2Var);
                }
                tl2Var.invalidate();
                return;
        }
    }

    public lb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
