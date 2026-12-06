package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.t;
import org.telegram.ui.u;
public final class m58 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public m58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((PhotoViewer) ((li8) obj).c).B2 = null;
                return;
            case 19:
                ((rp8) obj).m1 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        boolean z3;
        float f = 0.0f;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 1:
                q58 q58Var = (q58) ((jg0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) q58Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q58Var.e = null;
                    return;
                }
                return;
            case 2:
                wa8 wa8Var = (wa8) this.b;
                ni1 ni1Var = wa8Var.Y;
                if (ni1Var != null) {
                    if (ni1Var.getParent() != null) {
                        ((ViewGroup) wa8Var.Y.getParent()).removeView(wa8Var.Y);
                    }
                    wa8Var.Y = null;
                }
                wa8Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 3:
                wb8 wb8Var = (wb8) this.b;
                dd8 dd8Var = wb8Var.b8;
                dd8Var.invalidate();
                wb8Var.setAnimatedTop(0);
                dd8Var.v2 = true;
                View view = wb8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    wb8Var.v2.setTranslationY(((1.0f - wb8Var.getTopViewEnterProgress()) * wb8Var.v2.getLayoutParams().height) + wb8Var.I2);
                }
                dd8Var.E1 = null;
                return;
            case 4:
                TextView[] textViewArr = ((ad8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 5:
                se8 se8Var = (se8) this.b;
                if (animator.equals(se8Var.n)) {
                    se8Var.n = null;
                    return;
                }
                return;
            case 6:
                cf8 cf8Var = (cf8) ((q97) this.b).b;
                if (animator.equals(cf8Var.d)) {
                    cf8Var.d = null;
                    return;
                }
                return;
            case 7:
                ul.f3(((cf8) this.b).e, 1000L);
                return;
            case 8:
                fg8 fg8Var = (fg8) this.b;
                hg8 hg8Var = fg8Var.d0;
                hg8Var.r = null;
                boolean z5 = hg8Var.x;
                gg8[] gg8VarArr = hg8Var.n;
                if (z5) {
                    gg8VarArr[1].setVisibility(8);
                } else {
                    gg8 gg8Var = gg8VarArr[0];
                    gg8VarArr[0] = gg8VarArr[1];
                    gg8VarArr[1] = gg8Var;
                    gg8Var.setVisibility(8);
                    if (hg8Var.n[0].e == hg8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hg8Var.e = z;
                    hg8Var.h.i(1.0f, hg8Var.n[0].e);
                }
                hg8Var.s = false;
                fg8Var.V = false;
                fg8Var.U = false;
                hg8.l0(hg8Var).setEnabled(true);
                hg8Var.h.setEnabled(true);
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) ((li8) this.b).c;
                if (photoViewer.B2 != null) {
                    k58 k58Var = new k58(this, (byte) 23);
                    photoViewer.I2 = k58Var;
                    ul.f3(k58Var, 860L);
                    return;
                }
                return;
            case 10:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                e63 e63Var = photoViewer2.D1.b;
                e63Var.q();
                CropAreaView cropAreaView = e63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                c26 c26Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c26Var.b(z2);
                c26 c26Var2 = photoViewer2.L1;
                if (c26Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    c26Var2.b(z4);
                }
                if (photoViewer2.t4 != 3) {
                    photoViewer2.Y5 = 0.0f;
                }
                photoViewer2.n6 = -1;
                photoViewer2.d6 = 1.0f;
                photoViewer2.Z5 = 1.0f;
                photoViewer2.b6 = 0.0f;
                photoViewer2.c6 = 0.0f;
                photoViewer2.I2(1.0f);
                photoViewer2.u2 = true;
                photoViewer2.f0.invalidate();
                return;
            case 11:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                c26 c26Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c26Var3.b(z3);
                c26 c26Var4 = photoViewer3.L1;
                if (c26Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    c26Var4.b(z4);
                }
                if (photoViewer3.t4 != 3) {
                    photoViewer3.Y5 = 0.0f;
                }
                photoViewer3.n6 = -1;
                photoViewer3.d6 = 1.0f;
                photoViewer3.Z5 = 1.0f;
                photoViewer3.b6 = 0.0f;
                photoViewer3.c6 = 0.0f;
                photoViewer3.I2(1.0f);
                photoViewer3.u2 = true;
                photoViewer3.f0.invalidate();
                return;
            case 12:
                ((PhotoViewer) ((aj8) this.b).q0).y3[0].setTag(null);
                return;
            case 13:
                ((bj8) this.b).d.U1.k0 = 1.0f;
                return;
            case 14:
                PhotoViewer photoViewer4 = ((bj8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 15:
                ul.e3(new k58(this, (byte) 25));
                return;
            case 16:
                PhotoViewer photoViewer5 = ((wi8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    return;
                }
                return;
            case 17:
                vj8 vj8Var = (vj8) this.b;
                if (vj8Var.e == animator) {
                    vj8Var.c[1].setVisibility(8);
                    vj8Var.e = null;
                    return;
                }
                return;
            case 18:
                xk8 xk8Var = (xk8) this.b;
                if (xk8Var.C != null) {
                    xk8Var.C = null;
                    xk8Var.c();
                    return;
                }
                return;
            case 19:
                return;
            case 20:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    return;
                }
                return;
            case 21:
                cq8 cq8Var = (cq8) this.b;
                cq8Var.f = false;
                cq8Var.G = null;
                return;
            case 22:
                kr8 kr8Var = (kr8) this.b;
                if (kr8Var.r) {
                    f = 1.0f;
                }
                kr8Var.s = f;
                kr8Var.e();
                return;
            case 23:
                super.onAnimationEnd(animator);
                ((et8) this.b).x = null;
                return;
            case 24:
                super.onAnimationEnd(animator);
                wu8 wu8Var = (wu8) this.b;
                if (wu8Var.getParent() != null) {
                    ((ViewGroup) wu8Var.getParent()).removeView(wu8Var);
                    return;
                }
                return;
            case 25:
                gsc gscVar = (gsc) this.b;
                if (!gscVar.a) {
                    gscVar.W.w.T = true;
                    gscVar.W.w.invalidate();
                    return;
                }
                return;
            case 26:
                ((lx8) this.b).b.m6 = null;
                return;
            case 27:
                wy8 wy8Var = (wy8) this.b;
                if (!wy8Var.F) {
                    wy8Var.setVisibility(8);
                    return;
                }
                return;
            case 28:
                a29 a29Var = (a29) this.b;
                if (animator.equals(a29Var.d)) {
                    a29Var.d = null;
                    return;
                }
                return;
            default:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                gx8 gx8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                gx8Var.S = 1.0f;
                gx8Var.invalidate();
                profileStoriesView.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                PhotoViewer photoViewer = ((t) obj).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                return;
            case 11:
                return;
            case 27:
                ((wy8) obj).setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
