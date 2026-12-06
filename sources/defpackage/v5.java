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
                    svb.km = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    yv1 yv1Var = ((ep5) this.b).j;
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
            case 21:
                w44 w44Var = (w44) obj;
                if (animator.equals(w44Var.N0)) {
                    w44Var.N0 = null;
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
                    tta ttaVar = aVar.n[0];
                    if (ttaVar != null) {
                        ttaVar.setVisibility(4);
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
                    svb.km = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    yv1 yv1Var = ((ep5) obj).j;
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
                wd wdVar = (wd) obj2;
                if (wdVar.j1 == ((AnimatorSet) obj)) {
                    wdVar.j1 = null;
                    wdVar.m1 = true;
                    if (wdVar.l1 && wdVar.n1) {
                        wdVar.e();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ArrayList arrayList = ((sg0) obj2).b;
                arrayList.clear();
                arrayList.add((yl1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((sg0) obj2).c;
                arrayList2.clear();
                arrayList2.add((tl1) obj);
                return;
            case 6:
                ((ys0) obj2).run();
                return;
            case 7:
                ((o21) obj2).run();
                return;
            case 8:
                km1 km1Var = (km1) obj;
                gw1 gw1Var = (gw1) obj2;
                gw1Var.Z9 = 0.0f;
                if (animator == gw1Var.ac) {
                    ViewGroup viewGroup = (ViewGroup) km1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(km1Var);
                    }
                    gw1Var.o3 = null;
                    gw1Var.ac = null;
                    return;
                }
                return;
            case 9:
                qd2 qd2Var = ((nu1) obj2).b;
                qd2Var.setAlpha(1.0f);
                qd2Var.getTransitionParams().y0 = false;
                in inVar = new in("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((iv5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(qd2Var, inVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new f91(this, (byte) 9));
                animatorSet2.start();
                return;
            case 10:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((tw1) obj).run();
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
                    cy1 cy1Var = chatActivityEnterView.T0;
                    if (cy1Var != null) {
                        cy1Var.setVisibility(8);
                    }
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 12:
                ChatActivityEnterView chatActivityEnterView2 = ((oz1) obj2).d;
                hfa hfaVar = chatActivityEnterView2.q0;
                if (hfaVar != null && hfaVar.getTag() == ((ValueAnimator) obj)) {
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
                ve2 ve2Var = (ve2) obj2;
                ve2Var.M = 0.0f;
                ve2Var.L = 1.0f;
                ((cs1) obj).invalidate();
                ve2Var.U.invalidate();
                hp1 hp1Var = ve2Var.Z;
                if (hp1Var != null) {
                    hp1Var.run();
                    ve2Var.Z = null;
                    return;
                }
                return;
            case 17:
                CropAreaView cropAreaView = (CropAreaView) obj2;
                cropAreaView.setActualRect((RectF) obj);
                cropAreaView.l0 = null;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((si3) obj2).c0.k0 = null;
                ul.D2((tta) obj);
                return;
            case 19:
                hb3 hb3Var = (hb3) obj;
                if (hb3Var.getParent() != null) {
                    ((ViewGroup) hb3Var.getParent()).removeView(hb3Var);
                }
                ((xl3) obj2).X3 = null;
                return;
            case 20:
                rx3 rx3Var = ((ox3) obj2).a;
                if (rx3Var.k1.getVisibility() == 0) {
                    rx3Var.k1.setAlpha(1.0f);
                    rx3Var.k1.setVisibility(4);
                }
                ((o6d) obj).run();
                return;
            case 21:
                ce9 ce9Var = (ce9) obj;
                w44 w44Var = (w44) obj2;
                if (animator.equals(w44Var.N0)) {
                    ce9Var.setTranslationY(0.0f);
                    if (ce9Var == w44Var.E0) {
                        ce9Var.setPadding(0, 0, 0, w44Var.q2);
                    } else if (ce9Var == w44Var.Q) {
                        ce9Var.setPadding(ul.M(5.0f), 0, ul.M(5.0f), w44Var.q2);
                    } else if (ce9Var == w44Var.i0) {
                        ce9Var.setPadding(0, w44Var.c1, 0, w44Var.q2);
                    }
                    w44Var.N0 = null;
                    return;
                }
                return;
            case 22:
                ((ap4) obj2).f((dk8) obj);
                return;
            case 23:
                zt4 zt4Var = (zt4) obj2;
                zt4Var.removeView((ih5) obj);
                zt4Var.e.clear();
                zt4Var.a = null;
                zt4Var.b = false;
                return;
            case 24:
                zt4 zt4Var2 = (zt4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    zt4Var2.removeView((View) arrayList3.get(i2));
                }
                zt4Var2.e.clear();
                zt4Var2.a = null;
                zt4Var2.b = false;
                return;
            case 25:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((hx4) ((fn0) obj2).c).h.setVisibility(8);
                return;
            case 26:
                qx4 qx4Var = (qx4) obj2;
                qx4Var.i1 = null;
                qx4Var.k1 = null;
                nx4 nx4Var = (nx4) obj;
                if (nx4Var != null) {
                    nx4Var.run();
                    return;
                }
                return;
            case 27:
                qw5 qw5Var = (qw5) obj2;
                qw5Var.removeView((ih5) obj);
                qw5Var.d = null;
                qw5Var.a = null;
                qw5Var.b = false;
                return;
            case 28:
                ux5 ux5Var = (ux5) obj2;
                ux5Var.removeView((ih5) obj);
                ux5Var.c = null;
                ux5Var.e.T1 = null;
                ux5Var.a = false;
                return;
            default:
                qua quaVar = (qua) obj2;
                quaVar.setVisibility(8);
                quaVar.setX(0.0f);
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
                ((n21) obj).run();
                return;
            case 7:
                ((n21) obj).run();
                return;
            case 29:
                ((qua) obj).setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public v5(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
