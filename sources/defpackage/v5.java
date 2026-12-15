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
                AnimatorSet animatorSet = aVar.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.Q = null;
                    return;
                }
                return;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                if (animator.equals(actionBarLayout.r0)) {
                    actionBarLayout.i0.clear();
                    actionBarLayout.c0.clear();
                    actionBarLayout.d0.clear();
                    actionBarLayout.k0.clear();
                    actionBarLayout.p0 = 0;
                    actionBarLayout.q0 = null;
                    actionBarLayout.l0 = null;
                    vxb.em = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    yv1 yv1Var = ((cr5) this.b).j;
                    if (yv1Var != null) {
                        yv1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (animator.equals(chatActivityEnterView.g3)) {
                    chatActivityEnterView.g3 = null;
                    return;
                }
                return;
            case 22:
                m54 m54Var = (m54) obj;
                if (animator.equals(m54Var.N0)) {
                    m54Var.N0 = null;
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
                AnimatorSet animatorSet = aVar.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.Q = null;
                    sva svaVar = aVar.n[0];
                    if (svaVar != null) {
                        svaVar.setVisibility(4);
                    }
                    if (aVar.r != null && !TextUtils.isEmpty(aVar.B0)) {
                        aVar.r.setVisibility(4);
                    }
                    s6 s6Var = aVar.F;
                    if (s6Var != null) {
                        s6Var.setVisibility(4);
                    }
                    if (aVar.R == null) {
                        return;
                    }
                    while (true) {
                        View[] viewArr = aVar.R;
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
                actionBarLayout.s0.e();
                if (animator.equals(actionBarLayout.r0)) {
                    actionBarLayout.i0.clear();
                    actionBarLayout.c0.clear();
                    actionBarLayout.d0.clear();
                    actionBarLayout.k0.clear();
                    actionBarLayout.p0 = 0;
                    actionBarLayout.q0 = null;
                    actionBarLayout.l0 = null;
                    vxb.em = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    yv1 yv1Var = ((cr5) obj).j;
                    if (yv1Var != null) {
                        yv1Var.run();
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
                ce ceVar = (ce) obj2;
                if (ceVar.a == ((AnimatorSet) obj)) {
                    ceVar.a = null;
                    ceVar.c = true;
                    ceVar.g();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList = ((xg0) obj2).b;
                arrayList.clear();
                arrayList.add((dm1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((xg0) obj2).c;
                arrayList2.clear();
                arrayList2.add((yl1) obj);
                return;
            case 6:
                ((ct0) obj2).run();
                return;
            case 7:
                ((t21) obj2).run();
                return;
            case 8:
                lm1 lm1Var = (lm1) obj;
                gw1 gw1Var = (gw1) obj2;
                gw1Var.ca = 0.0f;
                if (animator == gw1Var.dc) {
                    ViewGroup viewGroup = (ViewGroup) lm1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(lm1Var);
                    }
                    gw1Var.o3 = null;
                    gw1Var.dc = null;
                    return;
                }
                return;
            case 9:
                yd2 yd2Var = ((nu1) obj2).b;
                yd2Var.setAlpha(1.0f);
                yd2Var.getTransitionParams().y0 = false;
                pn pnVar = new pn("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((gx5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(yd2Var, pnVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new o91(this, (byte) 9));
                animatorSet2.start();
                return;
            case 10:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((uw1) obj).run();
                return;
            case 11:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                ImageView imageView = chatActivityEnterView.Q0;
                if (animator.equals(chatActivityEnterView.g3)) {
                    if (((String) obj) != null) {
                        imageView.setVisibility(0);
                        chatActivityEnterView.getSendButtonInternal().setVisibility(8);
                    } else {
                        chatActivityEnterView.getSendButtonInternal().setVisibility(0);
                        imageView.setVisibility(8);
                    }
                    chatActivityEnterView.a1.setVisibility(8);
                    dy1 dy1Var = chatActivityEnterView.T0;
                    if (dy1Var != null) {
                        dy1Var.setVisibility(8);
                    }
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 12:
                ChatActivityEnterView chatActivityEnterView2 = ((oz1) obj2).d;
                zga zgaVar = chatActivityEnterView2.q0;
                if (zgaVar != null && zgaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView2.q0.setTag(null);
                    return;
                }
                return;
            case 13:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                chatActivityEnterView3.W0 = null;
                chatActivityEnterView3.z4.e();
                ((mx1) obj).run();
                return;
            case 14:
                ((nx1) obj).run();
                ((ChatActivityEnterView) obj2).z4.e();
                return;
            case 15:
                p22 p22Var = (p22) obj;
                b32 b32Var = (b32) obj2;
                if (b32Var.U3 == animator) {
                    b32Var.U3 = null;
                    b32Var.f3.t = 0.0f;
                    p22Var.setTranslationY(0.0f);
                    p22Var.u();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (((ChatAttachAlertPhotoLayout) ((rjd) obj2).a).D0()) {
                    ((hf9) obj).setIsVisible(false);
                    return;
                }
                return;
            case 17:
                hf2 hf2Var = (hf2) obj2;
                hf2Var.M = 0.0f;
                hf2Var.L = 1.0f;
                ((es1) obj).invalidate();
                hf2Var.U.invalidate();
                hp1 hp1Var = hf2Var.Z;
                if (hp1Var != null) {
                    hp1Var.run();
                    hf2Var.Z = null;
                    return;
                }
                return;
            case 18:
                CropAreaView cropAreaView = (CropAreaView) obj2;
                cropAreaView.setActualRect((RectF) obj);
                cropAreaView.l0 = null;
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((jj3) obj2).c0.k0 = null;
                bm.E2((sva) obj);
                return;
            case 20:
                yb3 yb3Var = (yb3) obj;
                if (yb3Var.getParent() != null) {
                    ((ViewGroup) yb3Var.getParent()).removeView(yb3Var);
                }
                ((nm3) obj2).X3 = null;
                return;
            case 21:
                hy3 hy3Var = ((ey3) obj2).a;
                if (hy3Var.k1.getVisibility() == 0) {
                    hy3Var.k1.setAlpha(1.0f);
                    hy3Var.k1.setVisibility(4);
                }
                ((u8d) obj).run();
                return;
            case 22:
                ag9 ag9Var = (ag9) obj;
                m54 m54Var = (m54) obj2;
                if (animator.equals(m54Var.N0)) {
                    ag9Var.setTranslationY(0.0f);
                    if (ag9Var == m54Var.E0) {
                        ag9Var.setPadding(0, 0, 0, m54Var.q2);
                    } else if (ag9Var == m54Var.Q) {
                        ag9Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), m54Var.q2);
                    } else if (ag9Var == m54Var.i0) {
                        ag9Var.setPadding(0, m54Var.c1, 0, m54Var.q2);
                    }
                    m54Var.N0 = null;
                    return;
                }
                return;
            case 23:
                ((rp4) obj2).f((dl8) obj);
                return;
            case 24:
                pu4 pu4Var = (pu4) obj2;
                pu4Var.removeView((gj5) obj);
                pu4Var.e.clear();
                pu4Var.a = null;
                pu4Var.b = false;
                return;
            case 25:
                pu4 pu4Var2 = (pu4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    pu4Var2.removeView((View) arrayList3.get(i2));
                }
                pu4Var2.e.clear();
                pu4Var2.a = null;
                pu4Var2.b = false;
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((yx4) ((ln0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                gy4 gy4Var = (gy4) obj2;
                gy4Var.i1 = null;
                gy4Var.k1 = null;
                dy4 dy4Var = (dy4) obj;
                if (dy4Var != null) {
                    dy4Var.run();
                    return;
                }
                return;
            case 28:
                py5 py5Var = (py5) obj2;
                py5Var.removeView((gj5) obj);
                py5Var.d = null;
                py5Var.a = null;
                py5Var.b = false;
                return;
            default:
                tz5 tz5Var = (tz5) obj2;
                tz5Var.removeView((gj5) obj);
                tz5Var.c = null;
                tz5Var.e.T1 = null;
                tz5Var.a = false;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) this.c).G.setVisibility(0);
                return;
            case 6:
                ((s21) obj).run();
                return;
            case 7:
                ((s21) obj).run();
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
