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
                    aje.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    tv1 tv1Var = ((ir5) this.b).j;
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
                t54 t54Var = (t54) obj;
                if (animator.equals(t54Var.Q0)) {
                    t54Var.Q0 = null;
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
                    hua huaVar = aVar.n[0];
                    if (huaVar != null) {
                        huaVar.setVisibility(4);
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
                    aje.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    tv1 tv1Var = ((ir5) obj).j;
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
                arrayList.add((gm1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((nh0) obj2).c;
                arrayList2.clear();
                arrayList2.add((bm1) obj);
                return;
            case 6:
                ((nt0) obj2).run();
                return;
            case 7:
                ((d31) obj2).run();
                return;
            case 8:
                om1 om1Var = (om1) obj;
                yv1 yv1Var = (yv1) obj2;
                yv1Var.ja = 0.0f;
                if (animator == yv1Var.kc) {
                    ViewGroup viewGroup = (ViewGroup) om1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(om1Var);
                    }
                    yv1Var.s3 = null;
                    yv1Var.kc = null;
                    return;
                }
                return;
            case 9:
                od2 od2Var = ((iu1) obj2).b;
                od2Var.setAlpha(1.0f);
                od2Var.getTransitionParams().y0 = false;
                bo boVar = new bo("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((zx5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(od2Var, boVar, 1.0f));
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
                    vx1 vx1Var = chatActivityEnterView2.W0;
                    if (vx1Var != null) {
                        vx1Var.setVisibility(8);
                    }
                    chatActivityEnterView2.setSlowModeButtonVisible(false);
                    chatActivityEnterView2.j3 = null;
                    chatActivityEnterView2.n3 = (byte) 0;
                    return;
                }
                return;
            case 14:
                ChatActivityEnterView chatActivityEnterView3 = ((jz1) obj2).d;
                fga fgaVar = chatActivityEnterView3.t0;
                if (fgaVar != null && fgaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView3.t0.setTag(null);
                    return;
                }
                return;
            case 15:
                j22 j22Var = (j22) obj;
                v22 v22Var = (v22) obj2;
                if (v22Var.X3 == animator) {
                    v22Var.X3 = null;
                    v22Var.i3.t = 0.0f;
                    j22Var.setTranslationY(0.0f);
                    j22Var.u();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (((ChatAttachAlertPhotoLayout) ((yu9) obj2).b).C0()) {
                    ((re9) obj).setIsVisible(false);
                    return;
                }
                return;
            case 17:
                ve2 ve2Var = (ve2) obj2;
                ve2Var.P = 0.0f;
                ve2Var.O = 1.0f;
                ((cs1) obj).invalidate();
                ve2Var.X.invalidate();
                ep1 ep1Var = ve2Var.c0;
                if (ep1Var != null) {
                    ep1Var.run();
                    ve2Var.c0 = null;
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
                ((yj3) obj2).f0.n0 = null;
                nm.F2((hua) obj);
                return;
            case 20:
                db3 db3Var = (db3) obj;
                if (db3Var.getParent() != null) {
                    ((ViewGroup) db3Var.getParent()).removeView(db3Var);
                }
                ((zm3) obj2).a4 = null;
                return;
            case 21:
                gz3 gz3Var = ((dz3) obj2).a;
                if (gz3Var.n1.getVisibility() == 0) {
                    gz3Var.n1.setAlpha(1.0f);
                    gz3Var.n1.setVisibility(4);
                }
                ((svf) obj).run();
                return;
            case 22:
                kf9 kf9Var = (kf9) obj;
                t54 t54Var = (t54) obj2;
                if (animator.equals(t54Var.Q0)) {
                    kf9Var.setTranslationY(0.0f);
                    if (kf9Var == t54Var.H0) {
                        kf9Var.setPadding(0, 0, 0, t54Var.s2);
                    } else if (kf9Var == t54Var.T) {
                        kf9Var.setPadding(nm.M(5.0f), 0, nm.M(5.0f), t54Var.s2);
                    } else if (kf9Var == t54Var.l0) {
                        kf9Var.setPadding(0, t54Var.f1, 0, t54Var.s2);
                    }
                    t54Var.Q0 = null;
                    return;
                }
                return;
            case 23:
                ((oq4) obj2).f((hh8) obj);
                return;
            case 24:
                lv4 lv4Var = (lv4) obj2;
                lv4Var.removeView((pj5) obj);
                lv4Var.e.clear();
                lv4Var.a = null;
                lv4Var.b = false;
                return;
            case 25:
                lv4 lv4Var2 = (lv4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    lv4Var2.removeView((View) arrayList3.get(i2));
                }
                lv4Var2.e.clear();
                lv4Var2.a = null;
                lv4Var2.b = false;
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((cz4) ((co0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                kz4 kz4Var = (kz4) obj2;
                kz4Var.l1 = null;
                kz4Var.n1 = null;
                hz4 hz4Var = (hz4) obj;
                if (hz4Var != null) {
                    hz4Var.run();
                    return;
                }
                return;
            case 28:
                jz5 jz5Var = (jz5) obj2;
                jz5Var.removeView((pj5) obj);
                jz5Var.d = null;
                jz5Var.a = null;
                jz5Var.b = false;
                return;
            default:
                j06 j06Var = (j06) obj2;
                j06Var.removeView((pj5) obj);
                j06Var.c = null;
                j06Var.e.W1 = null;
                j06Var.a = false;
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
                ((c31) obj).run();
                return;
            case 7:
                ((c31) obj).run();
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
