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
                    cyb.em = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    yv1 yv1Var = ((er5) this.b).j;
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
                o54 o54Var = (o54) obj;
                if (animator.equals(o54Var.N0)) {
                    o54Var.N0 = null;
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
                    vva vvaVar = aVar.n[0];
                    if (vvaVar != null) {
                        vvaVar.setVisibility(4);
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
                    cyb.em = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    yv1 yv1Var = ((er5) obj).j;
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
                animatorSet2.playTogether(ObjectAnimator.ofFloat((ix5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(yd2Var, pnVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new o91(this, (byte) 9));
                animatorSet2.start();
                return;
            case 10:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((vw1) obj).run();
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
                cha chaVar = chatActivityEnterView2.q0;
                if (chaVar != null && chaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView2.q0.setTag(null);
                    return;
                }
                return;
            case 13:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                chatActivityEnterView3.W0 = null;
                chatActivityEnterView3.z4.e();
                ((nx1) obj).run();
                return;
            case 14:
                ((ox1) obj).run();
                ((ChatActivityEnterView) obj2).z4.e();
                return;
            case 15:
                p22 p22Var = (p22) obj;
                b32 b32Var = (b32) obj2;
                if (b32Var.U3 == animator) {
                    b32Var.U3 = null;
                    b32Var.f3.t = 0.0f;
                    p22Var.setTranslationY(0.0f);
                    p22Var.v();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (((ChatAttachAlertPhotoLayout) ((akd) obj2).a).D0()) {
                    ((kf9) obj).setIsVisible(false);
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
                ((kj3) obj2).c0.k0 = null;
                bm.E2((vva) obj);
                return;
            case 20:
                yb3 yb3Var = (yb3) obj;
                if (yb3Var.getParent() != null) {
                    ((ViewGroup) yb3Var.getParent()).removeView(yb3Var);
                }
                ((om3) obj2).X3 = null;
                return;
            case 21:
                jy3 jy3Var = ((gy3) obj2).a;
                if (jy3Var.k1.getVisibility() == 0) {
                    jy3Var.k1.setAlpha(1.0f);
                    jy3Var.k1.setVisibility(4);
                }
                ((d9d) obj).run();
                return;
            case 22:
                dg9 dg9Var = (dg9) obj;
                o54 o54Var = (o54) obj2;
                if (animator.equals(o54Var.N0)) {
                    dg9Var.setTranslationY(0.0f);
                    if (dg9Var == o54Var.E0) {
                        dg9Var.setPadding(0, 0, 0, o54Var.q2);
                    } else if (dg9Var == o54Var.Q) {
                        dg9Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), o54Var.q2);
                    } else if (dg9Var == o54Var.i0) {
                        dg9Var.setPadding(0, o54Var.c1, 0, o54Var.q2);
                    }
                    o54Var.N0 = null;
                    return;
                }
                return;
            case 23:
                ((tp4) obj2).f((gl8) obj);
                return;
            case 24:
                ru4 ru4Var = (ru4) obj2;
                ru4Var.removeView((ij5) obj);
                ru4Var.e.clear();
                ru4Var.a = null;
                ru4Var.b = false;
                return;
            case 25:
                ru4 ru4Var2 = (ru4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    ru4Var2.removeView((View) arrayList3.get(i2));
                }
                ru4Var2.e.clear();
                ru4Var2.a = null;
                ru4Var2.b = false;
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((ay4) ((ln0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                iy4 iy4Var = (iy4) obj2;
                iy4Var.i1 = null;
                iy4Var.k1 = null;
                fy4 fy4Var = (fy4) obj;
                if (fy4Var != null) {
                    fy4Var.run();
                    return;
                }
                return;
            case 28:
                ry5 ry5Var = (ry5) obj2;
                ry5Var.removeView((ij5) obj);
                ry5Var.d = null;
                ry5Var.a = null;
                ry5Var.b = false;
                return;
            default:
                vz5 vz5Var = (vz5) obj2;
                vz5Var.removeView((ij5) obj);
                vz5Var.c = null;
                vz5Var.e.T1 = null;
                vz5Var.a = false;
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
