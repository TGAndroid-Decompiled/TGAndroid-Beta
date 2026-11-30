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

    public lb1(w32 w32Var, fb9 fb9Var) {
        this.a = (byte) 26;
        this.b = w32Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 17:
                ((r52) this.b).a.P = null;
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
                pr1Var.b8.O9 = null;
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
                fc2 fc2Var = jt1Var2.b;
                arrayList.remove(fc2Var);
                View view2 = lt1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    lt1Var.R.A0.invalidate();
                }
                fc2Var.setAlpha(1.0f);
                fc2Var.getTransitionParams().y0 = false;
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((r52) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.P)) {
                    chatAttachAlertPhotoLayout.d0 = true;
                    chatAttachAlertPhotoLayout.P = null;
                    return;
                }
                return;
            case 18:
                i62 i62Var = (i62) obj;
                j62 j62Var = i62Var.Q;
                j62Var.K = null;
                j62Var.L = false;
                i62Var.invalidate();
                return;
            case 19:
                g62 g62Var = (g62) obj;
                g62Var.b.R = true;
                g62Var.O.z.invalidate();
                return;
            case 20:
                ((a92) obj).w.setVisibility(4);
                return;
            case 21:
                u67 u67Var = (u67) obj;
                u67Var.j = false;
                u67Var.i = false;
                return;
            case 22:
                jd2 jd2Var = (jd2) obj;
                jd2Var.M = 0.0f;
                jd2Var.L = 1.0f;
                yq1 yq1Var = jd2Var.b0;
                if (yq1Var != null) {
                    yq1Var.invalidate();
                }
                jd2Var.U.invalidate();
                io1 io1Var = jd2Var.Z;
                if (io1Var != null) {
                    io1Var.run();
                    jd2Var.Z = null;
                    return;
                }
                return;
            case 23:
                ge2 ge2Var = (ge2) obj;
                ge2Var.setVisibility(8);
                ee2 ee2Var = ge2Var.b;
                if (ee2Var != null) {
                    ge2Var.removeView(ee2Var);
                    ge2Var.b = null;
                }
                ge2Var.e = null;
                return;
            case 24:
                ye2 ye2Var = (ye2) obj;
                rub rubVar = ye2Var.K1;
                if (rubVar != null) {
                    if (rubVar.getParent() != null) {
                        ((ViewGroup) ye2Var.K1.getParent()).removeView(ye2Var.K1);
                    }
                    ye2Var.K1 = null;
                }
                ye2Var.M1 = null;
                super.onAnimationEnd(animator);
                return;
            case 25:
                rub rubVar2 = (rub) obj;
                rubVar2.c = null;
                rubVar2.a.setShader(null);
                rubVar2.n = null;
                rubVar2.r = null;
                rubVar2.setImageDrawable(null);
                hl.C2(rubVar2);
                return;
            case 26:
                w32 w32Var = (w32) obj;
                ul4 ul4Var = w32Var.b;
                ul4Var.setAlpha(1.0f);
                fb9.w0(ul4Var);
                ((lg2) w32Var.d).c.removeView(ul4Var);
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
                tl2 tl2Var = (tl2) obj;
                tl2Var.l = 1.0f;
                ul2 ul2Var = tl2Var.p;
                if (ul2Var.n.contains(tl2Var)) {
                    tl2Var.c.K();
                    sl2 sl2Var = tl2Var.d;
                    if (sl2Var != null) {
                        sl2Var.pause();
                        tl2Var.d.release(null);
                        tl2Var.d = null;
                    }
                    TextureView textureView = tl2Var.e;
                    if (textureView != null) {
                        hl.C2(textureView);
                        tl2Var.e = null;
                    }
                    tl2Var.f = false;
                    ul2Var.n.remove(tl2Var);
                }
                ul2Var.invalidate();
                return;
        }
    }

    public lb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
