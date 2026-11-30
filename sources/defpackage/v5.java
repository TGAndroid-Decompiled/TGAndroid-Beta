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
                    pqb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    uu1 uu1Var = ((ul5) this.b).j;
                    if (uu1Var != null) {
                        uu1Var.run();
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
                s12 s12Var = (s12) obj;
                AnimatorSet animatorSet2 = s12Var.A0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    s12Var.A0 = null;
                    s12Var.B0 = (byte) 0;
                    return;
                }
                return;
            case 20:
                x24 x24Var = (x24) obj;
                if (animator.equals(x24Var.N0)) {
                    x24Var.N0 = null;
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
        hsa hsaVar;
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
                    qoa qoaVar = aVar.n[0];
                    if (qoaVar != null) {
                        qoaVar.setVisibility(4);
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
                    pqb.mm = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    uu1 uu1Var = ((ul5) obj).j;
                    if (uu1Var != null) {
                        uu1Var.run();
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
                ArrayList arrayList = ((pf0) obj2).b;
                arrayList.clear();
                arrayList.add((tk1) obj);
                return;
            case 4:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((pf0) obj2).c;
                arrayList2.clear();
                arrayList2.add((ok1) obj);
                return;
            case 5:
                ((fv0) obj2).run();
                return;
            case 6:
                ((l11) obj2).run();
                return;
            case 7:
                fl1 fl1Var = (fl1) obj;
                cv1 cv1Var = (cv1) obj2;
                cv1Var.Y9 = 0.0f;
                if (animator == cv1Var.Sb) {
                    ViewGroup viewGroup = (ViewGroup) fl1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(fl1Var);
                    }
                    cv1Var.o3 = null;
                    cv1Var.Sb = null;
                    return;
                }
                return;
            case 8:
                ec2 ec2Var = ((jt1) obj2).b;
                ec2Var.setAlpha(1.0f);
                ec2Var.getTransitionParams().y0 = false;
                pm pmVar = new pm("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((zr5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(ec2Var, pmVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new lb1(this, (byte) 7));
                animatorSet2.start();
                return;
            case 9:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((pv1) obj).run();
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
                    yw1 yw1Var = chatActivityEnterView.T0;
                    if (yw1Var != null) {
                        yw1Var.setVisibility(8);
                    }
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    return;
                }
                return;
            case 11:
                ChatActivityEnterView chatActivityEnterView2 = ((ky1) obj2).d;
                paa paaVar = chatActivityEnterView2.q0;
                if (paaVar != null && paaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView2.q0.setTag(null);
                    return;
                }
                return;
            case 12:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                chatActivityEnterView3.W0 = null;
                chatActivityEnterView3.z4.e();
                ((iw1) obj).run();
                return;
            case 13:
                ((jw1) obj).run();
                ((ChatActivityEnterView) obj2).z4.e();
                return;
            case 14:
                s12 s12Var = (s12) obj2;
                AnimatorSet animatorSet3 = s12Var.A0;
                if (animatorSet3 != null && animatorSet3.equals(animator) && (hsaVar = s12Var.m4) != null && !hsaVar.f) {
                    ((qn1) obj).run();
                    return;
                }
                return;
            case 15:
                id2 id2Var = (id2) obj2;
                id2Var.M = 0.0f;
                id2Var.L = 1.0f;
                ((yq1) obj).invalidate();
                id2Var.U.invalidate();
                io1 io1Var = id2Var.Z;
                if (io1Var != null) {
                    io1Var.run();
                    id2Var.Z = null;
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
                ((xg3) obj2).c0.k0 = null;
                gl.C2((qoa) obj);
                return;
            case 18:
                m93 m93Var = (m93) obj;
                if (m93Var.getParent() != null) {
                    ((ViewGroup) m93Var.getParent()).removeView(m93Var);
                }
                ((dk3) obj2).X3 = null;
                return;
            case 19:
                rv3 rv3Var = ((ov3) obj2).a;
                if (rv3Var.o1.getVisibility() == 0) {
                    rv3Var.o1.setAlpha(1.0f);
                    rv3Var.o1.setVisibility(4);
                }
                ((x0d) obj).run();
                return;
            case 20:
                l99 l99Var = (l99) obj;
                x24 x24Var = (x24) obj2;
                if (animator.equals(x24Var.N0)) {
                    l99Var.setTranslationY(0.0f);
                    if (l99Var == x24Var.E0) {
                        l99Var.setPadding(0, 0, 0, x24Var.q2);
                    } else if (l99Var == x24Var.Q) {
                        l99Var.setPadding(gl.M(5.0f), 0, gl.M(5.0f), x24Var.q2);
                    } else if (l99Var == x24Var.i0) {
                        l99Var.setPadding(0, x24Var.c1, 0, x24Var.q2);
                    }
                    x24Var.N0 = null;
                    return;
                }
                return;
            case 21:
                ((um4) obj2).f((h58) obj);
                return;
            case 22:
                rr4 rr4Var = (rr4) obj2;
                rr4Var.removeView((xd5) obj);
                rr4Var.e.clear();
                rr4Var.a = null;
                rr4Var.b = false;
                return;
            case 23:
                rr4 rr4Var2 = (rr4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    rr4Var2.removeView((View) arrayList3.get(i2));
                }
                rr4Var2.e.clear();
                rr4Var2.a = null;
                rr4Var2.b = false;
                return;
            case 24:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((tu4) ((cm0) obj2).c).h.setVisibility(8);
                return;
            case 25:
                xu4 xu4Var = (xu4) obj2;
                xu4Var.m1 = null;
                xu4Var.o1 = null;
                uu4 uu4Var = (uu4) obj;
                if (uu4Var != null) {
                    uu4Var.run();
                    return;
                }
                return;
            case 26:
                gt5 gt5Var = (gt5) obj2;
                gt5Var.removeView((xd5) obj);
                gt5Var.d = null;
                gt5Var.a = null;
                gt5Var.b = false;
                return;
            case 27:
                ku5 ku5Var = (ku5) obj2;
                ku5Var.removeView((xd5) obj);
                ku5Var.c = null;
                ku5Var.e.X1 = null;
                ku5Var.a = false;
                return;
            case 28:
                ppa ppaVar = (ppa) obj2;
                ppaVar.setVisibility(8);
                ppaVar.setX(0.0f);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                ia8 ia8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj;
                ImageReceiver imageReceiver = ia8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                ia8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet4 = ia8Var.s;
                if (animatorSet4 != null) {
                    animatorSet4.cancel();
                }
                AnimatorSet animatorSet5 = ia8Var.w;
                if (animatorSet5 != null) {
                    animatorSet5.cancel();
                }
                ia8Var.h = true;
                ia8Var.n = 1.0f;
                AnimatorSet animatorSet6 = new AnimatorSet();
                ia8Var.s = animatorSet6;
                animatorSet6.playTogether(ObjectAnimator.ofFloat(ia8Var, ia8Var.F, 0.0f, 1.0f));
                ia8Var.s.setDuration(250L);
                ia8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                ia8Var.s.addListener(new ga8(ia8Var, (byte) 0));
                ia8Var.s.start();
                AnimatorSet animatorSet7 = new AnimatorSet();
                photoViewer.B2 = animatorSet7;
                animatorSet7.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(t43.g);
                photoViewer.B2.addListener(new la8(this, (byte) 3));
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
                ((k11) obj).run();
                return;
            case 6:
                ((k11) obj).run();
                return;
            case 28:
                ((ppa) obj).setVisibility(0);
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
