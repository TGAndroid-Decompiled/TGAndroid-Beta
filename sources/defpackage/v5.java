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
                    brb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    rv1 rv1Var = ((pm5) this.b).j;
                    if (rv1Var != null) {
                        rv1Var.run();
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
            case 14:
                o22 o22Var = (o22) obj;
                AnimatorSet animatorSet2 = o22Var.A0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    o22Var.A0 = null;
                    o22Var.B0 = (byte) 0;
                    return;
                }
                return;
            case 20:
                t34 t34Var = (t34) obj;
                if (animator.equals(t34Var.N0)) {
                    t34Var.N0 = null;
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
        qsa qsaVar;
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
                    yoa yoaVar = aVar.n[0];
                    if (yoaVar != null) {
                        yoaVar.setVisibility(4);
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
                    brb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    rv1 rv1Var = ((pm5) obj).j;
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
                ArrayList arrayList = ((pg0) obj2).b;
                arrayList.clear();
                arrayList.add((rl1) obj);
                return;
            case 4:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((pg0) obj2).c;
                arrayList2.clear();
                arrayList2.add((ml1) obj);
                return;
            case 5:
                ((vs0) obj2).run();
                return;
            case 6:
                ((k21) obj2).run();
                return;
            case 7:
                dm1 dm1Var = (dm1) obj;
                zv1 zv1Var = (zv1) obj2;
                zv1Var.Y9 = 0.0f;
                if (animator == zv1Var.Sb) {
                    ViewGroup viewGroup = (ViewGroup) dm1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(dm1Var);
                    }
                    zv1Var.o3 = null;
                    zv1Var.Sb = null;
                    return;
                }
                return;
            case 8:
                bd2 bd2Var = ((gu1) obj2).b;
                bd2Var.setAlpha(1.0f);
                bd2Var.getTransitionParams().y0 = false;
                qn qnVar = new qn("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((us5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(bd2Var, qnVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new c91(this, (byte) 9));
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
            case 11:
                ChatActivityEnterView chatActivityEnterView2 = ((hz1) obj2).d;
                vaa vaaVar = chatActivityEnterView2.q0;
                if (vaaVar != null && vaaVar.getTag() == ((ValueAnimator) obj)) {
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
                o22 o22Var = (o22) obj2;
                AnimatorSet animatorSet3 = o22Var.A0;
                if (animatorSet3 != null && animatorSet3.equals(animator) && (qsaVar = o22Var.m4) != null && !qsaVar.f) {
                    ((oo1) obj).run();
                    return;
                }
                return;
            case 15:
                ge2 ge2Var = (ge2) obj2;
                ge2Var.M = 0.0f;
                ge2Var.L = 1.0f;
                ((wr1) obj).invalidate();
                ge2Var.U.invalidate();
                zo1 zo1Var = ge2Var.Z;
                if (zo1Var != null) {
                    zo1Var.run();
                    ge2Var.Z = null;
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
                ((xh3) obj2).c0.k0 = null;
                hm.B2((yoa) obj);
                return;
            case 18:
                la3 la3Var = (la3) obj;
                if (la3Var.getParent() != null) {
                    ((ViewGroup) la3Var.getParent()).removeView(la3Var);
                }
                ((bl3) obj2).X3 = null;
                return;
            case 19:
                nw3 nw3Var = ((kw3) obj2).a;
                if (nw3Var.o1.getVisibility() == 0) {
                    nw3Var.o1.setAlpha(1.0f);
                    nw3Var.o1.setVisibility(4);
                }
                ((i1d) obj).run();
                return;
            case 20:
                u99 u99Var = (u99) obj;
                t34 t34Var = (t34) obj2;
                if (animator.equals(t34Var.N0)) {
                    u99Var.setTranslationY(0.0f);
                    if (u99Var == t34Var.E0) {
                        u99Var.setPadding(0, 0, 0, t34Var.q2);
                    } else if (u99Var == t34Var.Q) {
                        u99Var.setPadding(hm.L(5.0f), 0, hm.L(5.0f), t34Var.q2);
                    } else if (u99Var == t34Var.i0) {
                        u99Var.setPadding(0, t34Var.c1, 0, t34Var.q2);
                    }
                    t34Var.N0 = null;
                    return;
                }
                return;
            case 21:
                ((an4) obj2).f((z48) obj);
                return;
            case 22:
                wr4 wr4Var = (wr4) obj2;
                wr4Var.removeView((te5) obj);
                wr4Var.e.clear();
                wr4Var.a = null;
                wr4Var.b = false;
                return;
            case 23:
                wr4 wr4Var2 = (wr4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    wr4Var2.removeView((View) arrayList3.get(i2));
                }
                wr4Var2.e.clear();
                wr4Var2.a = null;
                wr4Var2.b = false;
                return;
            case 24:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((cv4) ((cn0) obj2).c).h.setVisibility(8);
                return;
            case 25:
                kv4 kv4Var = (kv4) obj2;
                kv4Var.m1 = null;
                kv4Var.o1 = null;
                hv4 hv4Var = (hv4) obj;
                if (hv4Var != null) {
                    hv4Var.run();
                    return;
                }
                return;
            case 26:
                bu5 bu5Var = (bu5) obj2;
                bu5Var.removeView((te5) obj);
                bu5Var.d = null;
                bu5Var.a = null;
                bu5Var.b = false;
                return;
            case 27:
                fv5 fv5Var = (fv5) obj2;
                fv5Var.removeView((te5) obj);
                fv5Var.c = null;
                fv5Var.e.X1 = null;
                fv5Var.a = false;
                return;
            case 28:
                ypa ypaVar = (ypa) obj2;
                ypaVar.setVisibility(8);
                ypaVar.setX(0.0f);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                ta8 ta8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj;
                ImageReceiver imageReceiver = ta8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                ta8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet4 = ta8Var.s;
                if (animatorSet4 != null) {
                    animatorSet4.cancel();
                }
                AnimatorSet animatorSet5 = ta8Var.w;
                if (animatorSet5 != null) {
                    animatorSet5.cancel();
                }
                ta8Var.h = true;
                ta8Var.n = 1.0f;
                AnimatorSet animatorSet6 = new AnimatorSet();
                ta8Var.s = animatorSet6;
                animatorSet6.playTogether(ObjectAnimator.ofFloat(ta8Var, ta8Var.F, 0.0f, 1.0f));
                ta8Var.s.setDuration(250L);
                ta8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                ta8Var.s.addListener(new ra8(ta8Var, (byte) 0));
                ta8Var.s.start();
                AnimatorSet animatorSet7 = new AnimatorSet();
                photoViewer.B2 = animatorSet7;
                animatorSet7.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(r53.g);
                photoViewer.B2.addListener(new t88(this, (byte) 5));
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
                ((j21) obj).run();
                return;
            case 6:
                ((j21) obj).run();
                return;
            case 28:
                ((ypa) obj).setVisibility(0);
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
