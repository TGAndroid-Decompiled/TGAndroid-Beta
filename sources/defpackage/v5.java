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
                    j6c.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    rw1 rw1Var = ((zv5) this.b).j;
                    if (rw1Var != null) {
                        rw1Var.run();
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
                i84 i84Var = (i84) obj;
                if (animator.equals(i84Var.Q0)) {
                    i84Var.Q0 = null;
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
                    t3b t3bVar = aVar.n[0];
                    if (t3bVar != null) {
                        t3bVar.setVisibility(4);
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
                    j6c.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    rw1 rw1Var = ((zv5) obj).j;
                    if (rw1Var != null) {
                        rw1Var.run();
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
                de deVar = (de) obj2;
                if (deVar.a == ((AnimatorSet) obj)) {
                    deVar.a = null;
                    deVar.c = true;
                    deVar.g();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList = ((ih0) obj2).b;
                arrayList.clear();
                arrayList.add((zm1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((ih0) obj2).c;
                arrayList2.clear();
                arrayList2.add((um1) obj);
                return;
            case 6:
                ((rt0) obj2).run();
                return;
            case 7:
                ((l31) obj2).run();
                return;
            case 8:
                hn1 hn1Var = (hn1) obj;
                zw1 zw1Var = (zw1) obj2;
                zw1Var.ga = 0.0f;
                if (animator == zw1Var.hc) {
                    ViewGroup viewGroup = (ViewGroup) hn1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(hn1Var);
                    }
                    zw1Var.r3 = null;
                    zw1Var.hc = null;
                    return;
                }
                return;
            case 9:
                bf2 bf2Var = ((gv1) obj2).b;
                bf2Var.setAlpha(1.0f);
                bf2Var.getTransitionParams().y0 = false;
                qn qnVar = new qn("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((o26) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(bf2Var, qnVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new fa1(this, (byte) 9));
                animatorSet2.start();
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.C4.e();
                ((iy1) obj).run();
                return;
            case 11:
                ((jy1) obj).run();
                ((ChatActivityEnterView) obj2).C4.e();
                return;
            case 12:
                ((ChatActivityEnterView) obj2).t4 = null;
                ((ox1) obj).run();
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
                    zy1 zy1Var = chatActivityEnterView2.W0;
                    if (zy1Var != null) {
                        zy1Var.setVisibility(8);
                    }
                    chatActivityEnterView2.setSlowModeButtonVisible(false);
                    chatActivityEnterView2.j3 = null;
                    chatActivityEnterView2.n3 = (byte) 0;
                    return;
                }
                return;
            case 14:
                ChatActivityEnterView chatActivityEnterView3 = ((n02) obj2).d;
                zoa zoaVar = chatActivityEnterView3.t0;
                if (zoaVar != null && zoaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView3.t0.setTag(null);
                    return;
                }
                return;
            case 15:
                r32 r32Var = (r32) obj;
                d42 d42Var = (d42) obj2;
                if (d42Var.X3 == animator) {
                    d42Var.X3 = null;
                    d42Var.i3.t = 0.0f;
                    r32Var.setTranslationY(0.0f);
                    r32Var.u();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (((ChatAttachAlertPhotoLayout) ((y2a) obj2).b).C0()) {
                    ((im9) obj).setIsVisible(false);
                    return;
                }
                return;
            case 17:
                jg2 jg2Var = (jg2) obj2;
                jg2Var.P = 0.0f;
                jg2Var.O = 1.0f;
                ((xs1) obj).invalidate();
                jg2Var.X.invalidate();
                fq1 fq1Var = jg2Var.c0;
                if (fq1Var != null) {
                    fq1Var.run();
                    jg2Var.c0 = null;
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
                ((yl3) obj2).f0.n0 = null;
                cm.E2((t3b) obj);
                return;
            case 20:
                ed3 ed3Var = (ed3) obj;
                if (ed3Var.getParent() != null) {
                    ((ViewGroup) ed3Var.getParent()).removeView(ed3Var);
                }
                ((bp3) obj2).a4 = null;
                return;
            case 21:
                f14 f14Var = ((c14) obj2).a;
                if (f14Var.n1.getVisibility() == 0) {
                    f14Var.n1.setAlpha(1.0f);
                    f14Var.n1.setVisibility(4);
                }
                ((ojd) obj).run();
                return;
            case 22:
                bn9 bn9Var = (bn9) obj;
                i84 i84Var = (i84) obj2;
                if (animator.equals(i84Var.Q0)) {
                    bn9Var.setTranslationY(0.0f);
                    if (bn9Var == i84Var.H0) {
                        bn9Var.setPadding(0, 0, 0, i84Var.s2);
                    } else if (bn9Var == i84Var.T) {
                        bn9Var.setPadding(cm.M(5.0f), 0, cm.M(5.0f), i84Var.s2);
                    } else if (bn9Var == i84Var.l0) {
                        bn9Var.setPadding(0, i84Var.f1, 0, i84Var.s2);
                    }
                    i84Var.Q0 = null;
                    return;
                }
                return;
            case 23:
                ((nt4) obj2).f((pr8) obj);
                return;
            case 24:
                ny4 ny4Var = (ny4) obj2;
                ny4Var.removeView((eo5) obj);
                ny4Var.e.clear();
                ny4Var.a = null;
                ny4Var.b = false;
                return;
            case 25:
                ny4 ny4Var2 = (ny4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    ny4Var2.removeView((View) arrayList3.get(i2));
                }
                ny4Var2.e.clear();
                ny4Var2.a = null;
                ny4Var2.b = false;
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((e25) ((co0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                m25 m25Var = (m25) obj2;
                m25Var.l1 = null;
                m25Var.n1 = null;
                j25 j25Var = (j25) obj;
                if (j25Var != null) {
                    j25Var.run();
                    return;
                }
                return;
            case 28:
                x36 x36Var = (x36) obj2;
                x36Var.removeView((eo5) obj);
                x36Var.d = null;
                x36Var.a = null;
                x36Var.b = false;
                return;
            default:
                b56 b56Var = (b56) obj2;
                b56Var.removeView((eo5) obj);
                b56Var.c = null;
                b56Var.e.W1 = null;
                b56Var.a = false;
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
                ((k31) obj).run();
                return;
            case 7:
                ((k31) obj).run();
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
