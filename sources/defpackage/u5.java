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
public final class u5 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public u5(Object obj, Object obj2, byte b) {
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
                    yle.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    tv1 tv1Var = ((kr5) this.b).j;
                    if (tv1Var != null) {
                        tv1Var.run();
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
                u54 u54Var = (u54) obj;
                if (animator.equals(u54Var.Q0)) {
                    u54Var.Q0 = null;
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
                    bwa bwaVar = aVar.n[0];
                    if (bwaVar != null) {
                        bwaVar.setVisibility(4);
                    }
                    if (aVar.r != null && !TextUtils.isEmpty(aVar.E0)) {
                        aVar.r.setVisibility(4);
                    }
                    r6 r6Var = aVar.I;
                    if (r6Var != null) {
                        r6Var.setVisibility(4);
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
                    yle.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    tv1 tv1Var = ((kr5) obj).j;
                    if (tv1Var != null) {
                        tv1Var.run();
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
                ye yeVar = (ye) obj2;
                if (yeVar.a == ((AnimatorSet) obj)) {
                    yeVar.a = null;
                    yeVar.c = true;
                    yeVar.g();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList = ((nh0) obj2).b;
                arrayList.clear();
                arrayList.add((hm1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((nh0) obj2).c;
                arrayList2.clear();
                arrayList2.add((cm1) obj);
                return;
            case 6:
                ((nt0) obj2).run();
                return;
            case 7:
                ((e31) obj2).run();
                return;
            case 8:
                pm1 pm1Var = (pm1) obj;
                yv1 yv1Var = (yv1) obj2;
                yv1Var.ja = 0.0f;
                if (animator == yv1Var.kc) {
                    ViewGroup viewGroup = (ViewGroup) pm1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(pm1Var);
                    }
                    yv1Var.s3 = null;
                    yv1Var.kc = null;
                    return;
                }
                return;
            case 9:
                pd2 pd2Var = ((ju1) obj2).b;
                pd2Var.setAlpha(1.0f);
                pd2Var.getTransitionParams().y0 = false;
                bo boVar = new bo("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((ay5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(pd2Var, boVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new sz0(this, (byte) 10));
                animatorSet2.start();
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.C4.e();
                ((hx1) obj).run();
                return;
            case 11:
                ((jx1) obj).run();
                ((ChatActivityEnterView) obj2).C4.e();
                return;
            case 12:
                ((ChatActivityEnterView) obj2).t4 = null;
                ((hx1) obj).run();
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
                    wx1 wx1Var = chatActivityEnterView2.W0;
                    if (wx1Var != null) {
                        wx1Var.setVisibility(8);
                    }
                    chatActivityEnterView2.setSlowModeButtonVisible(false);
                    chatActivityEnterView2.j3 = null;
                    chatActivityEnterView2.n3 = (byte) 0;
                    return;
                }
                return;
            case 14:
                ChatActivityEnterView chatActivityEnterView3 = ((kz1) obj2).d;
                zha zhaVar = chatActivityEnterView3.t0;
                if (zhaVar != null && zhaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView3.t0.setTag(null);
                    return;
                }
                return;
            case 15:
                k22 k22Var = (k22) obj;
                w22 w22Var = (w22) obj2;
                if (w22Var.X3 == animator) {
                    w22Var.X3 = null;
                    w22Var.i3.t = 0.0f;
                    k22Var.setTranslationY(0.0f);
                    k22Var.u();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (((ChatAttachAlertPhotoLayout) ((sw9) obj2).b).C0()) {
                    ((jg9) obj).setIsVisible(false);
                    return;
                }
                return;
            case 17:
                we2 we2Var = (we2) obj2;
                we2Var.P = 0.0f;
                we2Var.O = 1.0f;
                ((es1) obj).invalidate();
                we2Var.X.invalidate();
                jp1 jp1Var = we2Var.c0;
                if (jp1Var != null) {
                    jp1Var.run();
                    we2Var.c0 = null;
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
                ((zj3) obj2).f0.n0 = null;
                nm.F2((bwa) obj);
                return;
            case 20:
                eb3 eb3Var = (eb3) obj;
                if (eb3Var.getParent() != null) {
                    ((ViewGroup) eb3Var.getParent()).removeView(eb3Var);
                }
                ((an3) obj2).a4 = null;
                return;
            case 21:
                hz3 hz3Var = ((ez3) obj2).a;
                if (hz3Var.n1.getVisibility() == 0) {
                    hz3Var.n1.setAlpha(1.0f);
                    hz3Var.n1.setVisibility(4);
                }
                ((ozf) obj).run();
                return;
            case 22:
                ch9 ch9Var = (ch9) obj;
                u54 u54Var = (u54) obj2;
                if (animator.equals(u54Var.Q0)) {
                    ch9Var.setTranslationY(0.0f);
                    if (ch9Var == u54Var.H0) {
                        ch9Var.setPadding(0, 0, 0, u54Var.s2);
                    } else if (ch9Var == u54Var.T) {
                        ch9Var.setPadding(nm.M(5.0f), 0, nm.M(5.0f), u54Var.s2);
                    } else if (ch9Var == u54Var.l0) {
                        ch9Var.setPadding(0, u54Var.f1, 0, u54Var.s2);
                    }
                    u54Var.Q0 = null;
                    return;
                }
                return;
            case 23:
                ((pq4) obj2).f((zh8) obj);
                return;
            case 24:
                mv4 mv4Var = (mv4) obj2;
                mv4Var.removeView((rj5) obj);
                mv4Var.e.clear();
                mv4Var.a = null;
                mv4Var.b = false;
                return;
            case 25:
                mv4 mv4Var2 = (mv4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    mv4Var2.removeView((View) arrayList3.get(i2));
                }
                mv4Var2.e.clear();
                mv4Var2.a = null;
                mv4Var2.b = false;
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((dz4) ((co0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                lz4 lz4Var = (lz4) obj2;
                lz4Var.l1 = null;
                lz4Var.n1 = null;
                iz4 iz4Var = (iz4) obj;
                if (iz4Var != null) {
                    iz4Var.run();
                    return;
                }
                return;
            case 28:
                lz5 lz5Var = (lz5) obj2;
                lz5Var.removeView((rj5) obj);
                lz5Var.d = null;
                lz5Var.a = null;
                lz5Var.b = false;
                return;
            default:
                k06 k06Var = (k06) obj2;
                k06Var.removeView((rj5) obj);
                k06Var.c = null;
                k06Var.e.W1 = null;
                k06Var.a = false;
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
                ((d31) obj).run();
                return;
            case 7:
                ((d31) obj).run();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public u5(Runnable runnable, Runnable runnable2, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = runnable2;
    }
}
