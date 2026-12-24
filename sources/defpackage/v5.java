package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class v5 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public v5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                AnimatorSet animatorSet = aVar.T;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.T = null;
                    return;
                }
                return;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                if (animator.equals(actionBarLayout.u0)) {
                    actionBarLayout.l0.clear();
                    actionBarLayout.f0.clear();
                    actionBarLayout.g0.clear();
                    actionBarLayout.n0.clear();
                    actionBarLayout.s0 = 0;
                    actionBarLayout.t0 = null;
                    actionBarLayout.o0 = null;
                    l8c.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    qx1 qx1Var = ((gx5) this.b).j;
                    if (qx1Var != null) {
                        qx1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.j3 = null;
                    return;
                }
                return;
            case 22:
                p94 p94Var = (p94) obj;
                if (animator.equals(p94Var.Q0)) {
                    p94Var.Q0 = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean[] zArr;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj2;
                AnimatorSet animatorSet = aVar.T;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.T = null;
                    p5b p5bVar = aVar.n[0];
                    if (p5bVar != null) {
                        p5bVar.setVisibility(4);
                    }
                    if (aVar.r != null && !TextUtils.isEmpty(aVar.E0)) {
                        aVar.r.setVisibility(4);
                    }
                    s6 s6Var = aVar.I;
                    if (s6Var != null) {
                        s6Var.setVisibility(4);
                    }
                    if (aVar.U == null) {
                        return;
                    }
                    while (true) {
                        View[] viewArr = aVar.U;
                        if (i < viewArr.length) {
                            View view = viewArr[i];
                            if (view != null && ((zArr = (boolean[]) obj) == null || i >= zArr.length || zArr[i])) {
                                view.setVisibility(4);
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                actionBarLayout.v0.e();
                if (animator.equals(actionBarLayout.u0)) {
                    actionBarLayout.l0.clear();
                    actionBarLayout.f0.clear();
                    actionBarLayout.g0.clear();
                    actionBarLayout.n0.clear();
                    actionBarLayout.s0 = 0;
                    actionBarLayout.t0 = null;
                    actionBarLayout.o0 = null;
                    l8c.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    qx1 qx1Var = ((gx5) obj).j;
                    if (qx1Var != null) {
                        qx1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((ActionBarLayout) obj2).n = false;
                ((e) obj).onPreviewOpenAnimationEnd();
                return;
            case 3:
                df dfVar = (df) obj2;
                if (dfVar.a == ((AnimatorSet) obj)) {
                    dfVar.a = null;
                    dfVar.c = true;
                    dfVar.g();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList = ((ji0) obj2).b;
                arrayList.clear();
                arrayList.add((xn1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((ji0) obj2).c;
                arrayList2.clear();
                arrayList2.add((sn1) obj);
                return;
            case 6:
                ((qu0) obj2).run();
                return;
            case 7:
                ((l41) obj2).run();
                return;
            case 8:
                fo1 fo1Var = (fo1) obj;
                yx1 yx1Var = (yx1) obj2;
                yx1Var.ia = 0.0f;
                if (animator == yx1Var.jc) {
                    ViewGroup viewGroup = (ViewGroup) fo1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(fo1Var);
                    }
                    yx1Var.s3 = null;
                    yx1Var.jc = null;
                    return;
                }
                return;
            case 9:
                eg2 eg2Var = ((ew1) obj2).b;
                eg2Var.setAlpha(1.0f);
                eg2Var.getTransitionParams().y0 = false;
                ro roVar = new ro("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((v36) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(eg2Var, roVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new q01(this, (byte) 11));
                animatorSet2.start();
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.C4.e();
                ((iz1) obj).run();
                return;
            case 11:
                ((kz1) obj).run();
                ((ChatActivityEnterView) obj2).C4.e();
                return;
            case 12:
                ((ChatActivityEnterView) obj2).t4 = null;
                ((iz1) obj).run();
                return;
            case 13:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                ImageView imageView = chatActivityEnterView2.T0;
                if (animator.equals(chatActivityEnterView2.j3)) {
                    if (((String) obj) != null) {
                        imageView.setVisibility(0);
                        chatActivityEnterView2.getSendButtonInternal().setVisibility(8);
                    } else {
                        chatActivityEnterView2.getSendButtonInternal().setVisibility(0);
                        imageView.setVisibility(8);
                    }
                    chatActivityEnterView2.d1.setVisibility(8);
                    xz1 xz1Var = chatActivityEnterView2.W0;
                    if (xz1Var != null) {
                        xz1Var.setVisibility(8);
                    }
                    chatActivityEnterView2.setSlowModeButtonVisible(false);
                    chatActivityEnterView2.j3 = null;
                    chatActivityEnterView2.n3 = (byte) 0;
                    return;
                }
                return;
            case 14:
                ChatActivityEnterView chatActivityEnterView3 = ((l12) obj2).d;
                qqa qqaVar = chatActivityEnterView3.t0;
                if (qqaVar != null && qqaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView3.t0.setTag(null);
                    return;
                }
                return;
            case 15:
                o42 o42Var = (o42) obj;
                a52 a52Var = (a52) obj2;
                if (a52Var.X3 == animator) {
                    a52Var.X3 = null;
                    a52Var.i3.t = 0.0f;
                    o42Var.setTranslationY(0.0f);
                    o42Var.u();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (((ChatAttachAlertPhotoLayout) ((n4a) obj2).b).C0()) {
                    ((bo9) obj).setIsVisible(false);
                    return;
                }
                return;
            case 17:
                nh2 nh2Var = (nh2) obj2;
                nh2Var.P = 0.0f;
                nh2Var.O = 1.0f;
                ((vt1) obj).invalidate();
                nh2Var.X.invalidate();
                zq1 zq1Var = nh2Var.c0;
                if (zq1Var != null) {
                    zq1Var.run();
                    nh2Var.c0 = null;
                    return;
                }
                return;
            case 18:
                CropAreaView cropAreaView = (CropAreaView) obj2;
                cropAreaView.setActualRect((RectF) obj);
                cropAreaView.o0 = null;
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((dn3) obj2).f0.n0 = null;
                cn.F2((p5b) obj);
                return;
            case 20:
                ie3 ie3Var = (ie3) obj;
                if (ie3Var.getParent() != null) {
                    ((ViewGroup) ie3Var.getParent()).removeView(ie3Var);
                }
                ((gq3) obj2).a4 = null;
                return;
            case 21:
                n24 n24Var = ((k24) obj2).a;
                if (n24Var.n1.getVisibility() == 0) {
                    n24Var.n1.setAlpha(1.0f);
                    n24Var.n1.setVisibility(4);
                }
                ((dmd) obj).run();
                return;
            case 22:
                uo9 uo9Var = (uo9) obj;
                p94 p94Var = (p94) obj2;
                if (animator.equals(p94Var.Q0)) {
                    uo9Var.setTranslationY(0.0f);
                    if (uo9Var == p94Var.H0) {
                        uo9Var.setPadding(0, 0, 0, p94Var.s2);
                    } else if (uo9Var == p94Var.T) {
                        uo9Var.setPadding(cn.M(5.0f), 0, cn.M(5.0f), p94Var.s2);
                    } else if (uo9Var == p94Var.l0) {
                        uo9Var.setPadding(0, p94Var.f1, 0, p94Var.s2);
                    }
                    p94Var.Q0 = null;
                    return;
                }
                return;
            case 23:
                ((su4) obj2).f((aq8) obj);
                return;
            case 24:
                rz4 rz4Var = (rz4) obj2;
                rz4Var.removeView((lp5) obj);
                rz4Var.e.clear();
                rz4Var.a = null;
                rz4Var.b = false;
                return;
            case 25:
                rz4 rz4Var2 = (rz4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    rz4Var2.removeView((View) arrayList3.get(i2));
                }
                rz4Var2.e.clear();
                rz4Var2.a = null;
                rz4Var2.b = false;
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((i35) ((cp0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                q35 q35Var = (q35) obj2;
                q35Var.l1 = null;
                q35Var.n1 = null;
                n35 n35Var = (n35) obj;
                if (n35Var != null) {
                    n35Var.run();
                    return;
                }
                return;
            case 28:
                f56 f56Var = (f56) obj2;
                f56Var.removeView((lp5) obj);
                f56Var.d = null;
                f56Var.a = null;
                f56Var.b = false;
                return;
            default:
                j66 j66Var = (j66) obj2;
                j66Var.removeView((lp5) obj);
                j66Var.c = null;
                j66Var.e.W1 = null;
                j66Var.a = false;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) this.c).J.setVisibility(0);
                return;
            case 6:
                ((k41) obj).run();
                return;
            case 7:
                ((k41) obj).run();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public v5(Runnable runnable, Runnable runnable2, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = runnable2;
    }
}
