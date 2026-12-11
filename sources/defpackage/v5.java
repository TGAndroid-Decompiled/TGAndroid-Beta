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
                    jwb.km = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    zv1 zv1Var = ((hq5) this.b).j;
                    if (zv1Var != null) {
                        zv1Var.run();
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
                y44 y44Var = (y44) obj;
                if (animator.equals(y44Var.N0)) {
                    y44Var.N0 = null;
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
                    kua kuaVar = aVar.n[0];
                    if (kuaVar != null) {
                        kuaVar.setVisibility(4);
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
                    jwb.km = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    zv1 zv1Var = ((hq5) obj).j;
                    if (zv1Var != null) {
                        zv1Var.run();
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
                be beVar = (be) obj2;
                if (beVar.a == ((AnimatorSet) obj)) {
                    beVar.a = null;
                    beVar.c = true;
                    beVar.g();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList = ((xg0) obj2).b;
                arrayList.clear();
                arrayList.add((am1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((xg0) obj2).c;
                arrayList2.clear();
                arrayList2.add((vl1) obj);
                return;
            case 6:
                ((ct0) obj2).run();
                return;
            case 7:
                ((t21) obj2).run();
                return;
            case 8:
                mm1 mm1Var = (mm1) obj;
                hw1 hw1Var = (hw1) obj2;
                hw1Var.da = 0.0f;
                if (animator == hw1Var.ec) {
                    ViewGroup viewGroup = (ViewGroup) mm1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(mm1Var);
                    }
                    hw1Var.o3 = null;
                    hw1Var.ec = null;
                    return;
                }
                return;
            case 9:
                td2 td2Var = ((ou1) obj2).b;
                td2Var.setAlpha(1.0f);
                td2Var.getTransitionParams().y0 = false;
                on onVar = new on("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((kw5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(td2Var, onVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new l91(this, (byte) 9));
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
                ufa ufaVar = chatActivityEnterView2.q0;
                if (ufaVar != null && ufaVar.getTag() == ((ValueAnimator) obj)) {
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
                ye2 ye2Var = (ye2) obj2;
                ye2Var.M = 0.0f;
                ye2Var.L = 1.0f;
                ((fs1) obj).invalidate();
                ye2Var.U.invalidate();
                jp1 jp1Var = ye2Var.Z;
                if (jp1Var != null) {
                    jp1Var.run();
                    ye2Var.Z = null;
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
                ((xi3) obj2).c0.k0 = null;
                am.E2((kua) obj);
                return;
            case 19:
                kb3 kb3Var = (kb3) obj;
                if (kb3Var.getParent() != null) {
                    ((ViewGroup) kb3Var.getParent()).removeView(kb3Var);
                }
                ((am3) obj2).X3 = null;
                return;
            case 20:
                tx3 tx3Var = ((qx3) obj2).a;
                if (tx3Var.k1.getVisibility() == 0) {
                    tx3Var.k1.setAlpha(1.0f);
                    tx3Var.k1.setVisibility(4);
                }
                ((z6d) obj).run();
                return;
            case 21:
                ye9 ye9Var = (ye9) obj;
                y44 y44Var = (y44) obj2;
                if (animator.equals(y44Var.N0)) {
                    ye9Var.setTranslationY(0.0f);
                    if (ye9Var == y44Var.E0) {
                        ye9Var.setPadding(0, 0, 0, y44Var.q2);
                    } else if (ye9Var == y44Var.Q) {
                        ye9Var.setPadding(am.M(5.0f), 0, am.M(5.0f), y44Var.q2);
                    } else if (ye9Var == y44Var.i0) {
                        ye9Var.setPadding(0, y44Var.c1, 0, y44Var.q2);
                    }
                    y44Var.N0 = null;
                    return;
                }
                return;
            case 22:
                ((ep4) obj2).f((ok8) obj);
                return;
            case 23:
                cu4 cu4Var = (cu4) obj2;
                cu4Var.removeView((li5) obj);
                cu4Var.e.clear();
                cu4Var.a = null;
                cu4Var.b = false;
                return;
            case 24:
                cu4 cu4Var2 = (cu4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    cu4Var2.removeView((View) arrayList3.get(i2));
                }
                cu4Var2.e.clear();
                cu4Var2.a = null;
                cu4Var2.b = false;
                return;
            case 25:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((kx4) ((ln0) obj2).c).h.setVisibility(8);
                return;
            case 26:
                sx4 sx4Var = (sx4) obj2;
                sx4Var.i1 = null;
                sx4Var.k1 = null;
                px4 px4Var = (px4) obj;
                if (px4Var != null) {
                    px4Var.run();
                    return;
                }
                return;
            case 27:
                tx5 tx5Var = (tx5) obj2;
                tx5Var.removeView((li5) obj);
                tx5Var.d = null;
                tx5Var.a = null;
                tx5Var.b = false;
                return;
            case 28:
                xy5 xy5Var = (xy5) obj2;
                xy5Var.removeView((li5) obj);
                xy5Var.c = null;
                xy5Var.e.T1 = null;
                xy5Var.a = false;
                return;
            default:
                hva hvaVar = (hva) obj2;
                hvaVar.setVisibility(8);
                hvaVar.setX(0.0f);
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
                ((hva) obj).setVisibility(0);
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
