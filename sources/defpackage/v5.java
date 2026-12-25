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
                    d7c.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    ox1 ox1Var = ((cx5) this.b).j;
                    if (ox1Var != null) {
                        ox1Var.run();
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
                n94 n94Var = (n94) obj;
                if (animator.equals(n94Var.Q0)) {
                    n94Var.Q0 = null;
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
                    q4b q4bVar = aVar.n[0];
                    if (q4bVar != null) {
                        q4bVar.setVisibility(4);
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
                    d7c.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    ox1 ox1Var = ((cx5) obj).j;
                    if (ox1Var != null) {
                        ox1Var.run();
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
                arrayList.add((vn1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((ji0) obj2).c;
                arrayList2.clear();
                arrayList2.add((qn1) obj);
                return;
            case 6:
                ((pu0) obj2).run();
                return;
            case 7:
                ((j41) obj2).run();
                return;
            case 8:
                do1 do1Var = (do1) obj;
                wx1 wx1Var = (wx1) obj2;
                wx1Var.ia = 0.0f;
                if (animator == wx1Var.jc) {
                    ViewGroup viewGroup = (ViewGroup) do1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(do1Var);
                    }
                    wx1Var.s3 = null;
                    wx1Var.jc = null;
                    return;
                }
                return;
            case 9:
                dg2 dg2Var = ((cw1) obj2).b;
                dg2Var.setAlpha(1.0f);
                dg2Var.getTransitionParams().y0 = false;
                ro roVar = new ro("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((s36) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(dg2Var, roVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new p01(this, (byte) 11));
                animatorSet2.start();
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.C4.e();
                ((gz1) obj).run();
                return;
            case 11:
                ((iz1) obj).run();
                ((ChatActivityEnterView) obj2).C4.e();
                return;
            case 12:
                ((ChatActivityEnterView) obj2).t4 = null;
                ((gz1) obj).run();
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
                    vz1 vz1Var = chatActivityEnterView2.W0;
                    if (vz1Var != null) {
                        vz1Var.setVisibility(8);
                    }
                    chatActivityEnterView2.setSlowModeButtonVisible(false);
                    chatActivityEnterView2.j3 = null;
                    chatActivityEnterView2.n3 = (byte) 0;
                    return;
                }
                return;
            case 14:
                ChatActivityEnterView chatActivityEnterView3 = ((j12) obj2).d;
                qpa qpaVar = chatActivityEnterView3.t0;
                if (qpaVar != null && qpaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView3.t0.setTag(null);
                    return;
                }
                return;
            case 15:
                m42 m42Var = (m42) obj;
                y42 y42Var = (y42) obj2;
                if (y42Var.X3 == animator) {
                    y42Var.X3 = null;
                    y42Var.i3.t = 0.0f;
                    m42Var.setTranslationY(0.0f);
                    m42Var.u();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (((ChatAttachAlertPhotoLayout) ((m3a) obj2).b).C0()) {
                    ((bn9) obj).setIsVisible(false);
                    return;
                }
                return;
            case 17:
                lh2 lh2Var = (lh2) obj2;
                lh2Var.P = 0.0f;
                lh2Var.O = 1.0f;
                ((tt1) obj).invalidate();
                lh2Var.X.invalidate();
                xq1 xq1Var = lh2Var.c0;
                if (xq1Var != null) {
                    xq1Var.run();
                    lh2Var.c0 = null;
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
                ((bn3) obj2).f0.n0 = null;
                cn.F2((q4b) obj);
                return;
            case 20:
                ge3 ge3Var = (ge3) obj;
                if (ge3Var.getParent() != null) {
                    ((ViewGroup) ge3Var.getParent()).removeView(ge3Var);
                }
                ((eq3) obj2).a4 = null;
                return;
            case 21:
                l24 l24Var = ((i24) obj2).a;
                if (l24Var.n1.getVisibility() == 0) {
                    l24Var.n1.setAlpha(1.0f);
                    l24Var.n1.setVisibility(4);
                }
                ((ukd) obj).run();
                return;
            case 22:
                un9 un9Var = (un9) obj;
                n94 n94Var = (n94) obj2;
                if (animator.equals(n94Var.Q0)) {
                    un9Var.setTranslationY(0.0f);
                    if (un9Var == n94Var.H0) {
                        un9Var.setPadding(0, 0, 0, n94Var.s2);
                    } else if (un9Var == n94Var.T) {
                        un9Var.setPadding(cn.M(5.0f), 0, cn.M(5.0f), n94Var.s2);
                    } else if (un9Var == n94Var.l0) {
                        un9Var.setPadding(0, n94Var.f1, 0, n94Var.s2);
                    }
                    n94Var.Q0 = null;
                    return;
                }
                return;
            case 23:
                ((qu4) obj2).f((uo8) obj);
                return;
            case 24:
                pz4 pz4Var = (pz4) obj2;
                pz4Var.removeView((hp5) obj);
                pz4Var.e.clear();
                pz4Var.a = null;
                pz4Var.b = false;
                return;
            case 25:
                pz4 pz4Var2 = (pz4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    pz4Var2.removeView((View) arrayList3.get(i2));
                }
                pz4Var2.e.clear();
                pz4Var2.a = null;
                pz4Var2.b = false;
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((g35) ((bp0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                o35 o35Var = (o35) obj2;
                o35Var.l1 = null;
                o35Var.n1 = null;
                l35 l35Var = (l35) obj;
                if (l35Var != null) {
                    l35Var.run();
                    return;
                }
                return;
            case 28:
                c56 c56Var = (c56) obj2;
                c56Var.removeView((hp5) obj);
                c56Var.d = null;
                c56Var.a = null;
                c56Var.b = false;
                return;
            default:
                g66 g66Var = (g66) obj2;
                g66Var.removeView((hp5) obj);
                g66Var.c = null;
                g66Var.e.W1 = null;
                g66Var.a = false;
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
                ((i41) obj).run();
                return;
            case 7:
                ((i41) obj).run();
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
