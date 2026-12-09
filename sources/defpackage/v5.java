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
                    nwb.km = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    cw1 cw1Var = ((iq5) this.b).j;
                    if (cw1Var != null) {
                        cw1Var.run();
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
                a54 a54Var = (a54) obj;
                if (animator.equals(a54Var.N0)) {
                    a54Var.N0 = null;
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
                    qua quaVar = aVar.n[0];
                    if (quaVar != null) {
                        quaVar.setVisibility(4);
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
                    nwb.km = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    cw1 cw1Var = ((iq5) obj).j;
                    if (cw1Var != null) {
                        cw1Var.run();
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
                pm1 pm1Var = (pm1) obj;
                kw1 kw1Var = (kw1) obj2;
                kw1Var.Z9 = 0.0f;
                if (animator == kw1Var.ac) {
                    ViewGroup viewGroup = (ViewGroup) pm1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(pm1Var);
                    }
                    kw1Var.o3 = null;
                    kw1Var.ac = null;
                    return;
                }
                return;
            case 9:
                vd2 vd2Var = ((ru1) obj2).b;
                vd2Var.setAlpha(1.0f);
                vd2Var.getTransitionParams().y0 = false;
                pn pnVar = new pn("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((mw5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(vd2Var, pnVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new l91(this, (byte) 9));
                animatorSet2.start();
                return;
            case 10:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((xw1) obj).run();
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
                    hy1 hy1Var = chatActivityEnterView.T0;
                    if (hy1Var != null) {
                        hy1Var.setVisibility(8);
                    }
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 12:
                ChatActivityEnterView chatActivityEnterView2 = ((sz1) obj2).d;
                cga cgaVar = chatActivityEnterView2.q0;
                if (cgaVar != null && cgaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView2.q0.setTag(null);
                    return;
                }
                return;
            case 13:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                chatActivityEnterView3.W0 = null;
                chatActivityEnterView3.z4.e();
                ((qx1) obj).run();
                return;
            case 14:
                ((rx1) obj).run();
                ((ChatActivityEnterView) obj2).z4.e();
                return;
            case 15:
                t22 t22Var = (t22) obj;
                f32 f32Var = (f32) obj2;
                if (f32Var.U3 == animator) {
                    f32Var.U3 = null;
                    f32Var.f3.t = 0.0f;
                    t22Var.setTranslationY(0.0f);
                    t22Var.u();
                    return;
                }
                return;
            case 16:
                ze2 ze2Var = (ze2) obj2;
                ze2Var.M = 0.0f;
                ze2Var.L = 1.0f;
                ((hs1) obj).invalidate();
                ze2Var.U.invalidate();
                wj1 wj1Var = ze2Var.Z;
                if (wj1Var != null) {
                    wj1Var.run();
                    ze2Var.Z = null;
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
                ((yi3) obj2).c0.k0 = null;
                bm.E2((qua) obj);
                return;
            case 19:
                mb3 mb3Var = (mb3) obj;
                if (mb3Var.getParent() != null) {
                    ((ViewGroup) mb3Var.getParent()).removeView(mb3Var);
                }
                ((bm3) obj2).X3 = null;
                return;
            case 20:
                wx3 wx3Var = ((sx3) obj2).a;
                if (wx3Var.k1.getVisibility() == 0) {
                    wx3Var.k1.setAlpha(1.0f);
                    wx3Var.k1.setVisibility(4);
                }
                ((i7d) obj).run();
                return;
            case 21:
                hf9 hf9Var = (hf9) obj;
                a54 a54Var = (a54) obj2;
                if (animator.equals(a54Var.N0)) {
                    hf9Var.setTranslationY(0.0f);
                    if (hf9Var == a54Var.E0) {
                        hf9Var.setPadding(0, 0, 0, a54Var.q2);
                    } else if (hf9Var == a54Var.Q) {
                        hf9Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), a54Var.q2);
                    } else if (hf9Var == a54Var.i0) {
                        hf9Var.setPadding(0, a54Var.c1, 0, a54Var.q2);
                    }
                    a54Var.N0 = null;
                    return;
                }
                return;
            case 22:
                ((gp4) obj2).f((mk8) obj);
                return;
            case 23:
                eu4 eu4Var = (eu4) obj2;
                eu4Var.removeView((mi5) obj);
                eu4Var.e.clear();
                eu4Var.a = null;
                eu4Var.b = false;
                return;
            case 24:
                eu4 eu4Var2 = (eu4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    eu4Var2.removeView((View) arrayList3.get(i2));
                }
                eu4Var2.e.clear();
                eu4Var2.a = null;
                eu4Var2.b = false;
                return;
            case 25:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((mx4) ((kn0) obj2).c).h.setVisibility(8);
                return;
            case 26:
                ux4 ux4Var = (ux4) obj2;
                ux4Var.i1 = null;
                ux4Var.k1 = null;
                rx4 rx4Var = (rx4) obj;
                if (rx4Var != null) {
                    rx4Var.run();
                    return;
                }
                return;
            case 27:
                vx5 vx5Var = (vx5) obj2;
                vx5Var.removeView((mi5) obj);
                vx5Var.d = null;
                vx5Var.a = null;
                vx5Var.b = false;
                return;
            case 28:
                zy5 zy5Var = (zy5) obj2;
                zy5Var.removeView((mi5) obj);
                zy5Var.c = null;
                zy5Var.e.T1 = null;
                zy5Var.a = false;
                return;
            default:
                nva nvaVar = (nva) obj2;
                nvaVar.setVisibility(8);
                nvaVar.setX(0.0f);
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
            case 29:
                ((nva) obj).setVisibility(0);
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
