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
                    ord.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    jx1 jx1Var = ((xw5) this.b).j;
                    if (jx1Var != null) {
                        jx1Var.run();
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
                j94 j94Var = (j94) obj;
                if (animator.equals(j94Var.Q0)) {
                    j94Var.Q0 = null;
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
                    i5b i5bVar = aVar.n[0];
                    if (i5bVar != null) {
                        i5bVar.setVisibility(4);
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
                    ord.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    jx1 jx1Var = ((xw5) obj).j;
                    if (jx1Var != null) {
                        jx1Var.run();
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
                cf cfVar = (cf) obj2;
                if (cfVar.a == ((AnimatorSet) obj)) {
                    cfVar.a = null;
                    cfVar.c = true;
                    cfVar.g();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList = ((gi0) obj2).b;
                arrayList.clear();
                arrayList.add((rn1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((gi0) obj2).c;
                arrayList2.clear();
                arrayList2.add((mn1) obj);
                return;
            case 6:
                ((lu0) obj2).run();
                return;
            case 7:
                ((f41) obj2).run();
                return;
            case 8:
                zn1 zn1Var = (zn1) obj;
                rx1 rx1Var = (rx1) obj2;
                rx1Var.ja = 0.0f;
                if (animator == rx1Var.kc) {
                    ViewGroup viewGroup = (ViewGroup) zn1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(zn1Var);
                    }
                    rx1Var.s3 = null;
                    rx1Var.kc = null;
                    return;
                }
                return;
            case 9:
                wf2 wf2Var = ((xv1) obj2).b;
                wf2Var.setAlpha(1.0f);
                wf2Var.getTransitionParams().y0 = false;
                po poVar = new po("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((n36) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(wf2Var, poVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new k01(this, (byte) 11));
                animatorSet2.start();
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.C4.e();
                ((bz1) obj).run();
                return;
            case 11:
                ((dz1) obj).run();
                ((ChatActivityEnterView) obj2).C4.e();
                return;
            case 12:
                ((ChatActivityEnterView) obj2).t4 = null;
                ((bz1) obj).run();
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
                    qz1 qz1Var = chatActivityEnterView2.W0;
                    if (qz1Var != null) {
                        qz1Var.setVisibility(8);
                    }
                    chatActivityEnterView2.setSlowModeButtonVisible(false);
                    chatActivityEnterView2.j3 = null;
                    chatActivityEnterView2.n3 = (byte) 0;
                    return;
                }
                return;
            case 14:
                ChatActivityEnterView chatActivityEnterView3 = ((e12) obj2).d;
                iqa iqaVar = chatActivityEnterView3.t0;
                if (iqaVar != null && iqaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView3.t0.setTag(null);
                    return;
                }
                return;
            case 15:
                h42 h42Var = (h42) obj;
                t42 t42Var = (t42) obj2;
                if (t42Var.X3 == animator) {
                    t42Var.X3 = null;
                    t42Var.i3.t = 0.0f;
                    h42Var.setTranslationY(0.0f);
                    h42Var.u();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (((ChatAttachAlertPhotoLayout) ((g4a) obj2).b).C0()) {
                    ((vn9) obj).setIsVisible(false);
                    return;
                }
                return;
            case 17:
                eh2 eh2Var = (eh2) obj2;
                eh2Var.P = 0.0f;
                eh2Var.O = 1.0f;
                ((pt1) obj).invalidate();
                eh2Var.X.invalidate();
                tq1 tq1Var = eh2Var.c0;
                if (tq1Var != null) {
                    tq1Var.run();
                    eh2Var.c0 = null;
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
                ((wm3) obj2).f0.n0 = null;
                an.F2((i5b) obj);
                return;
            case 20:
                ae3 ae3Var = (ae3) obj;
                if (ae3Var.getParent() != null) {
                    ((ViewGroup) ae3Var.getParent()).removeView(ae3Var);
                }
                ((zp3) obj2).a4 = null;
                return;
            case 21:
                i24 i24Var = ((e24) obj2).a;
                if (i24Var.n1.getVisibility() == 0) {
                    i24Var.n1.setAlpha(1.0f);
                    i24Var.n1.setVisibility(4);
                }
                ((i5f) obj).run();
                return;
            case 22:
                oo9 oo9Var = (oo9) obj;
                j94 j94Var = (j94) obj2;
                if (animator.equals(j94Var.Q0)) {
                    oo9Var.setTranslationY(0.0f);
                    if (oo9Var == j94Var.H0) {
                        oo9Var.setPadding(0, 0, 0, j94Var.s2);
                    } else if (oo9Var == j94Var.T) {
                        oo9Var.setPadding(an.M(5.0f), 0, an.M(5.0f), j94Var.s2);
                    } else if (oo9Var == j94Var.l0) {
                        oo9Var.setPadding(0, j94Var.f1, 0, j94Var.s2);
                    }
                    j94Var.Q0 = null;
                    return;
                }
                return;
            case 23:
                ((mu4) obj2).f((vp8) obj);
                return;
            case 24:
                lz4 lz4Var = (lz4) obj2;
                lz4Var.removeView((cp5) obj);
                lz4Var.e.clear();
                lz4Var.a = null;
                lz4Var.b = false;
                return;
            case 25:
                lz4 lz4Var2 = (lz4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    lz4Var2.removeView((View) arrayList3.get(i2));
                }
                lz4Var2.e.clear();
                lz4Var2.a = null;
                lz4Var2.b = false;
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((c35) ((yo0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                l35 l35Var = (l35) obj2;
                l35Var.l1 = null;
                l35Var.n1 = null;
                i35 i35Var = (i35) obj;
                if (i35Var != null) {
                    i35Var.run();
                    return;
                }
                return;
            case 28:
                x46 x46Var = (x46) obj2;
                x46Var.removeView((cp5) obj);
                x46Var.d = null;
                x46Var.a = null;
                x46Var.b = false;
                return;
            default:
                b66 b66Var = (b66) obj2;
                b66Var.removeView((cp5) obj);
                b66Var.c = null;
                b66Var.e.W1 = null;
                b66Var.a = false;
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
                ((e41) obj).run();
                return;
            case 7:
                ((e41) obj).run();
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
