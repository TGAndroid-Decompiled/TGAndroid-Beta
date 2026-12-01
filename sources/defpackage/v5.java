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
                    zsb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    gv1 gv1Var = ((vn5) this.b).j;
                    if (gv1Var != null) {
                        gv1Var.run();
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
                w34 w34Var = (w34) obj;
                if (animator.equals(w34Var.N0)) {
                    w34Var.N0 = null;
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
                    ara araVar = aVar.n[0];
                    if (araVar != null) {
                        araVar.setVisibility(4);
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
                    zsb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    gv1 gv1Var = ((vn5) obj).j;
                    if (gv1Var != null) {
                        gv1Var.run();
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
                ArrayList arrayList = ((zf0) obj2).b;
                arrayList.clear();
                arrayList.add((fl1) obj);
                return;
            case 4:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((zf0) obj2).c;
                arrayList2.clear();
                arrayList2.add((al1) obj);
                return;
            case 5:
                ((gs0) obj2).run();
                return;
            case 6:
                ((w11) obj2).run();
                return;
            case 7:
                rl1 rl1Var = (rl1) obj;
                ov1 ov1Var = (ov1) obj2;
                ov1Var.Z9 = 0.0f;
                if (animator == ov1Var.Vb) {
                    ViewGroup viewGroup = (ViewGroup) rl1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(rl1Var);
                    }
                    ov1Var.o3 = null;
                    ov1Var.Vb = null;
                    return;
                }
                return;
            case 8:
                yc2 yc2Var = ((vt1) obj2).b;
                yc2Var.setAlpha(1.0f);
                yc2Var.getTransitionParams().y0 = false;
                pm pmVar = new pm("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((zt5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(yc2Var, pmVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new n81(this, (byte) 9));
                animatorSet2.start();
                return;
            case 9:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((bw1) obj).run();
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
                    kx1 kx1Var = chatActivityEnterView.T0;
                    if (kx1Var != null) {
                        kx1Var.setVisibility(8);
                    }
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 11:
                ChatActivityEnterView chatActivityEnterView2 = ((wy1) obj2).d;
                wca wcaVar = chatActivityEnterView2.q0;
                if (wcaVar != null && wcaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView2.q0.setTag(null);
                    return;
                }
                return;
            case 12:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                chatActivityEnterView3.W0 = null;
                chatActivityEnterView3.z4.e();
                ((uw1) obj).run();
                return;
            case 13:
                ((vw1) obj).run();
                ((ChatActivityEnterView) obj2).z4.e();
                return;
            case 14:
                x12 x12Var = (x12) obj;
                j22 j22Var = (j22) obj2;
                if (j22Var.U3 == animator) {
                    j22Var.U3 = null;
                    j22Var.f3.t = 0.0f;
                    x12Var.setTranslationY(0.0f);
                    x12Var.t();
                    return;
                }
                return;
            case 15:
                de2 de2Var = (de2) obj2;
                de2Var.M = 0.0f;
                de2Var.L = 1.0f;
                ((jr1) obj).invalidate();
                de2Var.U.invalidate();
                no1 no1Var = de2Var.Z;
                if (no1Var != null) {
                    no1Var.run();
                    de2Var.Z = null;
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
                ((th3) obj2).c0.k0 = null;
                gl.C2((ara) obj);
                return;
            case 18:
                ja3 ja3Var = (ja3) obj;
                if (ja3Var.getParent() != null) {
                    ((ViewGroup) ja3Var.getParent()).removeView(ja3Var);
                }
                ((yk3) obj2).X3 = null;
                return;
            case 19:
                rw3 rw3Var = ((ow3) obj2).a;
                if (rw3Var.k1.getVisibility() == 0) {
                    rw3Var.k1.setAlpha(1.0f);
                    rw3Var.k1.setVisibility(4);
                }
                ((p3d) obj).run();
                return;
            case 20:
                qb9 qb9Var = (qb9) obj;
                w34 w34Var = (w34) obj2;
                if (animator.equals(w34Var.N0)) {
                    qb9Var.setTranslationY(0.0f);
                    if (qb9Var == w34Var.E0) {
                        qb9Var.setPadding(0, 0, 0, w34Var.q2);
                    } else if (qb9Var == w34Var.Q) {
                        qb9Var.setPadding(gl.M(5.0f), 0, gl.M(5.0f), w34Var.q2);
                    } else if (qb9Var == w34Var.i0) {
                        qb9Var.setPadding(0, w34Var.c1, 0, w34Var.q2);
                    }
                    w34Var.N0 = null;
                    return;
                }
                return;
            case 21:
                ((wn4) obj2).f((b58) obj);
                return;
            case 22:
                ss4 ss4Var = (ss4) obj2;
                ss4Var.removeView((zf5) obj);
                ss4Var.e.clear();
                ss4Var.a = null;
                ss4Var.b = false;
                return;
            case 23:
                ss4 ss4Var2 = (ss4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    ss4Var2.removeView((View) arrayList3.get(i2));
                }
                ss4Var2.e.clear();
                ss4Var2.a = null;
                ss4Var2.b = false;
                return;
            case 24:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((yv4) ((nm0) obj2).c).h.setVisibility(8);
                return;
            case 25:
                gw4 gw4Var = (gw4) obj2;
                gw4Var.i1 = null;
                gw4Var.k1 = null;
                dw4 dw4Var = (dw4) obj;
                if (dw4Var != null) {
                    dw4Var.run();
                    return;
                }
                return;
            case 26:
                hv5 hv5Var = (hv5) obj2;
                hv5Var.removeView((zf5) obj);
                hv5Var.d = null;
                hv5Var.a = null;
                hv5Var.b = false;
                return;
            case 27:
                lw5 lw5Var = (lw5) obj2;
                lw5Var.removeView((zf5) obj);
                lw5Var.c = null;
                lw5Var.e.T1 = null;
                lw5Var.a = false;
                return;
            case 28:
                yra yraVar = (yra) obj2;
                yraVar.setVisibility(8);
                yraVar.setX(0.0f);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                qc8 qc8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj;
                ImageReceiver imageReceiver = qc8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                qc8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet3 = qc8Var.s;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                }
                AnimatorSet animatorSet4 = qc8Var.w;
                if (animatorSet4 != null) {
                    animatorSet4.cancel();
                }
                qc8Var.h = true;
                qc8Var.n = 1.0f;
                AnimatorSet animatorSet5 = new AnimatorSet();
                qc8Var.s = animatorSet5;
                animatorSet5.playTogether(ObjectAnimator.ofFloat(qc8Var, qc8Var.F, 0.0f, 1.0f));
                qc8Var.s.setDuration(250L);
                qc8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                qc8Var.s.addListener(new oc8(qc8Var, (byte) 0));
                qc8Var.s.start();
                AnimatorSet animatorSet6 = new AnimatorSet();
                photoViewer.B2 = animatorSet6;
                animatorSet6.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(q53.g);
                photoViewer.B2.addListener(new qa8(this, (byte) 5));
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
                ((v11) obj).run();
                return;
            case 6:
                ((v11) obj).run();
                return;
            case 28:
                ((yra) obj).setVisibility(0);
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
