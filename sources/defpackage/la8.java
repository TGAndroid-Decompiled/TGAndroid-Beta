package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.t;
import org.telegram.ui.u;
public final class la8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public la8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((PhotoViewer) ((v5) obj).c).B2 = null;
                return;
            case 13:
                ((wk8) obj).q1 = null;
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
                ma8 ma8Var = (ma8) ((uj7) this.b).b;
                if (animator.equals(ma8Var.d)) {
                    ma8Var.d = null;
                    return;
                }
                return;
            case 1:
                gl.e3(((ma8) this.b).e, 1000L);
                return;
            case 2:
                pb8 pb8Var = (pb8) this.b;
                rb8 rb8Var = pb8Var.n0;
                rb8Var.r = null;
                boolean z5 = rb8Var.x;
                qb8[] qb8VarArr = rb8Var.n;
                if (z5) {
                    qb8VarArr[1].setVisibility(8);
                } else {
                    qb8 qb8Var = qb8VarArr[0];
                    qb8VarArr[0] = qb8VarArr[1];
                    qb8VarArr[1] = qb8Var;
                    qb8Var.setVisibility(8);
                    if (rb8Var.n[0].b == rb8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rb8Var.e = z;
                    rb8Var.h.i(1.0f, rb8Var.n[0].b);
                }
                rb8Var.s = false;
                pb8Var.i0 = false;
                pb8Var.h0 = false;
                rb8.j0(rb8Var).setEnabled(true);
                rb8Var.h.setEnabled(true);
                return;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    h58 h58Var = new h58(this, (byte) 14);
                    photoViewer.I2 = h58Var;
                    gl.e3(h58Var, 860L);
                    return;
                }
                return;
            case 4:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                k43 k43Var = photoViewer2.D1.b;
                k43Var.q();
                CropAreaView cropAreaView = k43Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                sy5 sy5Var = photoViewer2.c0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sy5Var.b(z2);
                sy5 sy5Var2 = photoViewer2.L1;
                if (sy5Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    sy5Var2.b(z4);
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
            case 5:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                sy5 sy5Var3 = photoViewer3.c0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sy5Var3.b(z3);
                sy5 sy5Var4 = photoViewer3.L1;
                if (sy5Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    sy5Var4.b(z4);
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
            case 6:
                ((PhotoViewer) ((ie8) this.b).q0).y3[0].setTag(null);
                return;
            case 7:
                ((je8) this.b).d.U1.k0 = 1.0f;
                return;
            case 8:
                PhotoViewer photoViewer4 = ((je8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 9:
                gl.d3(new h58(this, (byte) 16));
                return;
            case 10:
                PhotoViewer photoViewer5 = ((ee8) this.b).c;
                if (animator.equals(photoViewer5.Z7)) {
                    photoViewer5.Z7 = null;
                    return;
                }
                return;
            case 11:
                df8 df8Var = (df8) this.b;
                if (df8Var.e == animator) {
                    df8Var.c[1].setVisibility(8);
                    df8Var.e = null;
                    return;
                }
                return;
            case 12:
                fg8 fg8Var = (fg8) this.b;
                if (fg8Var.C != null) {
                    fg8Var.C = null;
                    fg8Var.c();
                    return;
                }
                return;
            case 13:
                return;
            case 14:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    return;
                }
                return;
            case 15:
                hl8 hl8Var = (hl8) this.b;
                hl8Var.f = false;
                hl8Var.G = null;
                return;
            case 16:
                rm8 rm8Var = (rm8) this.b;
                if (rm8Var.r) {
                    f = 1.0f;
                }
                rm8Var.s = f;
                rm8Var.e();
                return;
            case 17:
                super.onAnimationEnd(animator);
                ((mo8) this.b).x = null;
                return;
            case 18:
                super.onAnimationEnd(animator);
                fq8 fq8Var = (fq8) this.b;
                if (fq8Var.getParent() != null) {
                    ((ViewGroup) fq8Var.getParent()).removeView(fq8Var);
                    return;
                }
                return;
            case 19:
                ymc ymcVar = (ymc) this.b;
                if (!ymcVar.a) {
                    ymcVar.W.w.T = true;
                    ymcVar.W.w.invalidate();
                    return;
                }
                return;
            case 20:
                ((rs8) this.b).b.V5 = null;
                return;
            case 21:
                du8 du8Var = (du8) this.b;
                if (!du8Var.F) {
                    du8Var.setVisibility(8);
                    return;
                }
                return;
            case 22:
                fx8 fx8Var = (fx8) this.b;
                if (animator.equals(fx8Var.d)) {
                    fx8Var.d = null;
                    return;
                }
                return;
            case 23:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                ns8 ns8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                ns8Var.S = 1.0f;
                ns8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 24:
                ((m09) this.b).b();
                return;
            case 25:
                ((w59) this.b).h.setVisibility(8);
                return;
            case 26:
                ((Runnable) this.b).run();
                return;
            case 27:
                ((x69) this.b).y.c();
                return;
            case 28:
                l99 l99Var = (l99) this.b;
                View view = l99Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (l99Var.f1()) {
                    l99Var.invalidate();
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                ((mm9) this.b).w = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((t) obj).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                return;
            case 5:
                return;
            case 21:
                ((du8) obj).setVisibility(0);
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
