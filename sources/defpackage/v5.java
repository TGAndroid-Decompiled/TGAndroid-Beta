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
                    p0c.em = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    rv1 rv1Var = ((sr5) this.b).j;
                    if (rv1Var != null) {
                        rv1Var.run();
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
                n54 n54Var = (n54) obj;
                if (animator.equals(n54Var.N0)) {
                    n54Var.N0 = null;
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
                    xxa xxaVar = aVar.n[0];
                    if (xxaVar != null) {
                        xxaVar.setVisibility(4);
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
                    p0c.em = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    rv1 rv1Var = ((sr5) obj).j;
                    if (rv1Var != null) {
                        rv1Var.run();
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
                arrayList.add((am1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((xg0) obj2).c;
                arrayList2.clear();
                arrayList2.add((vl1) obj);
                return;
            case 6:
                ((ys0) obj2).run();
                return;
            case 7:
                ((q21) obj2).run();
                return;
            case 8:
                im1 im1Var = (im1) obj;
                zv1 zv1Var = (zv1) obj2;
                zv1Var.ea = 0.0f;
                if (animator == zv1Var.gc) {
                    ViewGroup viewGroup = (ViewGroup) im1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(im1Var);
                    }
                    zv1Var.p3 = null;
                    zv1Var.gc = null;
                    return;
                }
                return;
            case 9:
                yd2 yd2Var = ((gu1) obj2).b;
                yd2Var.setAlpha(1.0f);
                yd2Var.getTransitionParams().y0 = false;
                pn pnVar = new pn("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((wx5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(yd2Var, pnVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new l91(this, (byte) 9));
                animatorSet2.start();
                return;
            case 10:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((ow1) obj).run();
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
                    wx1 wx1Var = chatActivityEnterView.T0;
                    if (wx1Var != null) {
                        wx1Var.setVisibility(8);
                    }
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 12:
                ChatActivityEnterView chatActivityEnterView2 = ((hz1) obj2).d;
                bja bjaVar = chatActivityEnterView2.q0;
                if (bjaVar != null && bjaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView2.q0.setTag(null);
                    return;
                }
                return;
            case 13:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                chatActivityEnterView3.W0 = null;
                chatActivityEnterView3.z4.e();
                ((gx1) obj).run();
                return;
            case 14:
                ((hx1) obj).run();
                ((ChatActivityEnterView) obj2).z4.e();
                return;
            case 15:
                i22 i22Var = (i22) obj;
                u22 u22Var = (u22) obj2;
                if (u22Var.U3 == animator) {
                    u22Var.U3 = null;
                    u22Var.f3.t = 0.0f;
                    i22Var.setTranslationY(0.0f);
                    i22Var.u();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                if (((ChatAttachAlertPhotoLayout) ((vx9) obj2).b).C0()) {
                    ((ih9) obj).setIsVisible(false);
                    return;
                }
                return;
            case 17:
                hf2 hf2Var = (hf2) obj2;
                hf2Var.M = 0.0f;
                hf2Var.L = 1.0f;
                ((yr1) obj).invalidate();
                hf2Var.U.invalidate();
                ep1 ep1Var = hf2Var.Z;
                if (ep1Var != null) {
                    ep1Var.run();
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
                bm.F2((xxa) obj);
                return;
            case 20:
                tb3 tb3Var = (tb3) obj;
                if (tb3Var.getParent() != null) {
                    ((ViewGroup) tb3Var.getParent()).removeView(tb3Var);
                }
                ((om3) obj2).X3 = null;
                return;
            case 21:
                ly3 ly3Var = ((iy3) obj2).a;
                if (ly3Var.k1.getVisibility() == 0) {
                    ly3Var.k1.setAlpha(1.0f);
                    ly3Var.k1.setVisibility(4);
                }
                ((mcd) obj).run();
                return;
            case 22:
                bi9 bi9Var = (bi9) obj;
                n54 n54Var = (n54) obj2;
                if (animator.equals(n54Var.N0)) {
                    bi9Var.setTranslationY(0.0f);
                    if (bi9Var == n54Var.E0) {
                        bi9Var.setPadding(0, 0, 0, n54Var.p2);
                    } else if (bi9Var == n54Var.Q) {
                        bi9Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), n54Var.p2);
                    } else if (bi9Var == n54Var.i0) {
                        bi9Var.setPadding(0, n54Var.c1, 0, n54Var.p2);
                    }
                    n54Var.N0 = null;
                    return;
                }
                return;
            case 23:
                ((tp4) obj2).f((zm8) obj);
                return;
            case 24:
                ru4 ru4Var = (ru4) obj2;
                ru4Var.removeView((wj5) obj);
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
                ((hy4) ((jn0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                py4 py4Var = (py4) obj2;
                py4Var.i1 = null;
                py4Var.k1 = null;
                my4 my4Var = (my4) obj;
                if (my4Var != null) {
                    my4Var.run();
                    return;
                }
                return;
            case 28:
                fz5 fz5Var = (fz5) obj2;
                fz5Var.removeView((wj5) obj);
                fz5Var.d = null;
                fz5Var.a = null;
                fz5Var.b = false;
                return;
            default:
                j06 j06Var = (j06) obj2;
                j06Var.removeView((wj5) obj);
                j06Var.c = null;
                j06Var.e.T1 = null;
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
                ((a) this.c).G.setVisibility(0);
                return;
            case 6:
                ((p21) obj).run();
                return;
            case 7:
                ((p21) obj).run();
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
