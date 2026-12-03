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
                    wtb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    uv1 uv1Var = ((ro5) this.b).j;
                    if (uv1Var != null) {
                        uv1Var.run();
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
                s44 s44Var = (s44) obj;
                if (animator.equals(s44Var.N0)) {
                    s44Var.N0 = null;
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
                    wtb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    uv1 uv1Var = ((ro5) obj).j;
                    if (uv1Var != null) {
                        uv1Var.run();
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
                ArrayList arrayList = ((ng0) obj2).b;
                arrayList.clear();
                arrayList.add((tl1) obj);
                return;
            case 4:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((ng0) obj2).c;
                arrayList2.clear();
                arrayList2.add((ol1) obj);
                return;
            case 5:
                ((ts0) obj2).run();
                return;
            case 6:
                ((j21) obj2).run();
                return;
            case 7:
                fm1 fm1Var = (fm1) obj;
                cw1 cw1Var = (cw1) obj2;
                cw1Var.Z9 = 0.0f;
                if (animator == cw1Var.Vb) {
                    ViewGroup viewGroup = (ViewGroup) fm1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(fm1Var);
                    }
                    cw1Var.o3 = null;
                    cw1Var.Vb = null;
                    return;
                }
                return;
            case 8:
                md2 md2Var = ((ju1) obj2).b;
                md2Var.setAlpha(1.0f);
                md2Var.getTransitionParams().y0 = false;
                dn dnVar = new dn("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((vu5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(md2Var, dnVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new a91(this, (byte) 9));
                animatorSet2.start();
                return;
            case 9:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((pw1) obj).run();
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
                    yx1 yx1Var = chatActivityEnterView.T0;
                    if (yx1Var != null) {
                        yx1Var.setVisibility(8);
                    }
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 11:
                ChatActivityEnterView chatActivityEnterView2 = ((kz1) obj2).d;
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
                ((ix1) obj).run();
                return;
            case 13:
                ((jx1) obj).run();
                ((ChatActivityEnterView) obj2).z4.e();
                return;
            case 14:
                l22 l22Var = (l22) obj;
                x22 x22Var = (x22) obj2;
                if (x22Var.U3 == animator) {
                    x22Var.U3 = null;
                    x22Var.f3.t = 0.0f;
                    l22Var.setTranslationY(0.0f);
                    l22Var.t();
                    return;
                }
                return;
            case 15:
                re2 re2Var = (re2) obj2;
                re2Var.M = 0.0f;
                re2Var.L = 1.0f;
                ((xr1) obj).invalidate();
                re2Var.U.invalidate();
                cp1 cp1Var = re2Var.Z;
                if (cp1Var != null) {
                    cp1Var.run();
                    re2Var.Z = null;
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
                ((ni3) obj2).c0.k0 = null;
                pl.D2((ura) obj);
                return;
            case 18:
                db3 db3Var = (db3) obj;
                if (db3Var.getParent() != null) {
                    ((ViewGroup) db3Var.getParent()).removeView(db3Var);
                }
                ((sl3) obj2).X3 = null;
                return;
            case 19:
                mx3 mx3Var = ((jx3) obj2).a;
                if (mx3Var.k1.getVisibility() == 0) {
                    mx3Var.k1.setAlpha(1.0f);
                    mx3Var.k1.setVisibility(4);
                }
                ((s4d) obj).run();
                return;
            case 20:
                mc9 mc9Var = (mc9) obj;
                s44 s44Var = (s44) obj2;
                if (animator.equals(s44Var.N0)) {
                    mc9Var.setTranslationY(0.0f);
                    if (mc9Var == s44Var.E0) {
                        mc9Var.setPadding(0, 0, 0, s44Var.q2);
                    } else if (mc9Var == s44Var.Q) {
                        mc9Var.setPadding(pl.M(5.0f), 0, pl.M(5.0f), s44Var.q2);
                    } else if (mc9Var == s44Var.i0) {
                        mc9Var.setPadding(0, s44Var.c1, 0, s44Var.q2);
                    }
                    s44Var.N0 = null;
                    return;
                }
                return;
            case 21:
                ((ro4) obj2).f((v58) obj);
                return;
            case 22:
                nt4 nt4Var = (nt4) obj2;
                nt4Var.removeView((vg5) obj);
                nt4Var.e.clear();
                nt4Var.a = null;
                nt4Var.b = false;
                return;
            case 23:
                nt4 nt4Var2 = (nt4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    nt4Var2.removeView((View) arrayList3.get(i2));
                }
                nt4Var2.e.clear();
                nt4Var2.a = null;
                nt4Var2.b = false;
                return;
            case 24:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((tw4) ((an0) obj2).c).h.setVisibility(8);
                return;
            case 25:
                cx4 cx4Var = (cx4) obj2;
                cx4Var.i1 = null;
                cx4Var.k1 = null;
                zw4 zw4Var = (zw4) obj;
                if (zw4Var != null) {
                    zw4Var.run();
                    return;
                }
                return;
            case 26:
                dw5 dw5Var = (dw5) obj2;
                dw5Var.removeView((vg5) obj);
                dw5Var.d = null;
                dw5Var.a = null;
                dw5Var.b = false;
                return;
            case 27:
                hx5 hx5Var = (hx5) obj2;
                hx5Var.removeView((vg5) obj);
                hx5Var.c = null;
                hx5Var.e.T1 = null;
                hx5Var.a = false;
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
                photoViewer.B2.setInterpolator(k63.g);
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
                ((i21) obj).run();
                return;
            case 6:
                ((i21) obj).run();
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
