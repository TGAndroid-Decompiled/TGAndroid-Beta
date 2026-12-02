package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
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
                    xtb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    tv1 tv1Var = ((qo5) this.b).j;
                    if (tv1Var != null) {
                        tv1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (animator.equals(chatActivityEnterView.g3)) {
                    chatActivityEnterView.g3 = null;
                    return;
                }
                return;
            case 20:
                r44 r44Var = (r44) obj;
                if (animator.equals(r44Var.N0)) {
                    r44Var.N0 = null;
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
        boolean z;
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
                    ura uraVar = aVar.n[0];
                    if (uraVar != null) {
                        uraVar.setVisibility(4);
                    }
                    if (aVar.r != null && !TextUtils.isEmpty(aVar.B0)) {
                        aVar.r.setVisibility(4);
                    }
                    r6 r6Var = aVar.F;
                    if (r6Var != null) {
                        r6Var.setVisibility(4);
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
                    xtb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    tv1 tv1Var = ((qo5) obj).j;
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
                ArrayList arrayList = ((mg0) obj2).b;
                arrayList.clear();
                arrayList.add((sl1) obj);
                return;
            case 4:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((mg0) obj2).c;
                arrayList2.clear();
                arrayList2.add((nl1) obj);
                return;
            case 5:
                ((ss0) obj2).run();
                return;
            case 6:
                ((i21) obj2).run();
                return;
            case 7:
                em1 em1Var = (em1) obj;
                bw1 bw1Var = (bw1) obj2;
                bw1Var.Z9 = 0.0f;
                if (animator == bw1Var.Vb) {
                    ViewGroup viewGroup = (ViewGroup) em1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(em1Var);
                    }
                    bw1Var.o3 = null;
                    bw1Var.Vb = null;
                    return;
                }
                return;
            case 8:
                ld2 ld2Var = ((iu1) obj2).b;
                ld2Var.setAlpha(1.0f);
                ld2Var.getTransitionParams().y0 = false;
                cn cnVar = new cn("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((uu5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(ld2Var, cnVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new z81(this, (byte) 9));
                animatorSet2.start();
                return;
            case 9:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((ow1) obj).run();
                return;
            case 10:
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
                    xx1 xx1Var = chatActivityEnterView.T0;
                    if (xx1Var != null) {
                        xx1Var.setVisibility(8);
                    }
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 11:
                ChatActivityEnterView chatActivityEnterView2 = ((jz1) obj2).d;
                pda pdaVar = chatActivityEnterView2.q0;
                if (pdaVar != null && pdaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView2.q0.setTag(null);
                    return;
                }
                return;
            case 12:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                chatActivityEnterView3.W0 = null;
                chatActivityEnterView3.z4.e();
                ((hx1) obj).run();
                return;
            case 13:
                ((ix1) obj).run();
                ((ChatActivityEnterView) obj2).z4.e();
                return;
            case 14:
                k22 k22Var = (k22) obj;
                w22 w22Var = (w22) obj2;
                if (w22Var.U3 == animator) {
                    w22Var.U3 = null;
                    w22Var.f3.t = 0.0f;
                    k22Var.setTranslationY(0.0f);
                    k22Var.t();
                    return;
                }
                return;
            case 15:
                qe2 qe2Var = (qe2) obj2;
                qe2Var.M = 0.0f;
                qe2Var.L = 1.0f;
                ((wr1) obj).invalidate();
                qe2Var.U.invalidate();
                ap1 ap1Var = qe2Var.Z;
                if (ap1Var != null) {
                    ap1Var.run();
                    qe2Var.Z = null;
                    return;
                }
                return;
            case 16:
                CropAreaView cropAreaView = (CropAreaView) obj2;
                cropAreaView.setActualRect((RectF) obj);
                cropAreaView.l0 = null;
                return;
            case 17:
                super.onAnimationEnd(animator);
                ((mi3) obj2).c0.k0 = null;
                ol.C2((ura) obj);
                return;
            case 18:
                cb3 cb3Var = (cb3) obj;
                if (cb3Var.getParent() != null) {
                    ((ViewGroup) cb3Var.getParent()).removeView(cb3Var);
                }
                ((rl3) obj2).X3 = null;
                return;
            case 19:
                lx3 lx3Var = ((ix3) obj2).a;
                if (lx3Var.k1.getVisibility() == 0) {
                    lx3Var.k1.setAlpha(1.0f);
                    lx3Var.k1.setVisibility(4);
                }
                ((s4d) obj).run();
                return;
            case 20:
                mc9 mc9Var = (mc9) obj;
                r44 r44Var = (r44) obj2;
                if (animator.equals(r44Var.N0)) {
                    mc9Var.setTranslationY(0.0f);
                    if (mc9Var == r44Var.E0) {
                        mc9Var.setPadding(0, 0, 0, r44Var.q2);
                    } else if (mc9Var == r44Var.Q) {
                        mc9Var.setPadding(ol.M(5.0f), 0, ol.M(5.0f), r44Var.q2);
                    } else if (mc9Var == r44Var.i0) {
                        mc9Var.setPadding(0, r44Var.c1, 0, r44Var.q2);
                    }
                    r44Var.N0 = null;
                    return;
                }
                return;
            case 21:
                ((qo4) obj2).f((v58) obj);
                return;
            case 22:
                mt4 mt4Var = (mt4) obj2;
                mt4Var.removeView((ug5) obj);
                mt4Var.e.clear();
                mt4Var.a = null;
                mt4Var.b = false;
                return;
            case 23:
                mt4 mt4Var2 = (mt4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    mt4Var2.removeView((View) arrayList3.get(i2));
                }
                mt4Var2.e.clear();
                mt4Var2.a = null;
                mt4Var2.b = false;
                return;
            case 24:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((sw4) ((zm0) obj2).c).h.setVisibility(8);
                return;
            case 25:
                bx4 bx4Var = (bx4) obj2;
                bx4Var.i1 = null;
                bx4Var.k1 = null;
                yw4 yw4Var = (yw4) obj;
                if (yw4Var != null) {
                    yw4Var.run();
                    return;
                }
                return;
            case 26:
                cw5 cw5Var = (cw5) obj2;
                cw5Var.removeView((ug5) obj);
                cw5Var.d = null;
                cw5Var.a = null;
                cw5Var.b = false;
                return;
            case 27:
                gx5 gx5Var = (gx5) obj2;
                gx5Var.removeView((ug5) obj);
                gx5Var.c = null;
                gx5Var.e.T1 = null;
                gx5Var.a = false;
                return;
            case 28:
                vsa vsaVar = (vsa) obj2;
                vsaVar.setVisibility(8);
                vsaVar.setX(0.0f);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                kd8 kd8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj;
                ImageReceiver imageReceiver = kd8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                kd8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet3 = kd8Var.s;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                }
                AnimatorSet animatorSet4 = kd8Var.w;
                if (animatorSet4 != null) {
                    animatorSet4.cancel();
                }
                kd8Var.h = true;
                kd8Var.n = 1.0f;
                AnimatorSet animatorSet5 = new AnimatorSet();
                kd8Var.s = animatorSet5;
                animatorSet5.playTogether(ObjectAnimator.ofFloat(kd8Var, kd8Var.F, 0.0f, 1.0f));
                kd8Var.s.setDuration(250L);
                kd8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                kd8Var.s.addListener(new id8(kd8Var, (byte) 0));
                kd8Var.s.start();
                AnimatorSet animatorSet6 = new AnimatorSet();
                photoViewer.B2 = animatorSet6;
                animatorSet6.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(j63.g);
                photoViewer.B2.addListener(new kb8(this, (byte) 5));
                photoViewer.B2.start();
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
            case 5:
                ((h21) obj).run();
                return;
            case 6:
                ((h21) obj).run();
                return;
            case 28:
                ((vsa) obj).setVisibility(0);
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
