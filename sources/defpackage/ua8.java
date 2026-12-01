package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.t;
import org.telegram.ui.u;
public final class ua8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ua8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                ((PhotoViewer) ((v5) obj).c).B2 = null;
                return;
            case 15:
                ((mn8) obj).m1 = null;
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
                TextView[] textViewArr = ((va8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 1:
                nc8 nc8Var = (nc8) this.b;
                if (animator.equals(nc8Var.n)) {
                    nc8Var.n = null;
                    return;
                }
                return;
            case 2:
                xc8 xc8Var = (xc8) ((f87) this.b).b;
                if (animator.equals(xc8Var.d)) {
                    xc8Var.d = null;
                    return;
                }
                return;
            case 3:
                gl.e3(((xc8) this.b).e, 1000L);
                return;
            case 4:
                ae8 ae8Var = (ae8) this.b;
                ce8 ce8Var = ae8Var.t0;
                ce8Var.r = null;
                boolean z5 = ce8Var.x;
                be8[] be8VarArr = ce8Var.n;
                if (z5) {
                    be8VarArr[1].setVisibility(8);
                } else {
                    be8 be8Var = be8VarArr[0];
                    be8VarArr[0] = be8VarArr[1];
                    be8VarArr[1] = be8Var;
                    be8Var.setVisibility(8);
                    if (ce8Var.n[0].e == ce8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ce8Var.e = z;
                    ce8Var.h.i(1.0f, ce8Var.n[0].e);
                }
                ce8Var.s = false;
                ae8Var.o0 = false;
                ae8Var.n0 = false;
                ce8.l0(ce8Var).setEnabled(true);
                ce8Var.h.setEnabled(true);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    f58 f58Var = new f58(this, (byte) 19);
                    photoViewer.I2 = f58Var;
                    gl.e3(f58Var, 860L);
                    return;
                }
                return;
            case 6:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                h53 h53Var = photoViewer2.D1.b;
                h53Var.q();
                CropAreaView cropAreaView = h53Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                s06 s06Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s06Var.b(z2);
                s06 s06Var2 = photoViewer2.L1;
                if (s06Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    s06Var2.b(z4);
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
            case 7:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                s06 s06Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                s06Var3.b(z3);
                s06 s06Var4 = photoViewer3.L1;
                if (s06Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    s06Var4.b(z4);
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
            case 8:
                ((PhotoViewer) ((vg8) this.b).q0).y3[0].setTag(null);
                return;
            case 9:
                ((wg8) this.b).d.U1.k0 = 1.0f;
                return;
            case 10:
                PhotoViewer photoViewer4 = ((wg8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 11:
                gl.d3(new f58(this, (byte) 21));
                return;
            case 12:
                PhotoViewer photoViewer5 = ((rg8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    return;
                }
                return;
            case 13:
                qh8 qh8Var = (qh8) this.b;
                if (qh8Var.e == animator) {
                    qh8Var.c[1].setVisibility(8);
                    qh8Var.e = null;
                    return;
                }
                return;
            case 14:
                si8 si8Var = (si8) this.b;
                if (si8Var.C != null) {
                    si8Var.C = null;
                    si8Var.c();
                    return;
                }
                return;
            case 15:
                return;
            case 16:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    return;
                }
                return;
            case 17:
                xn8 xn8Var = (xn8) this.b;
                xn8Var.f = false;
                xn8Var.G = null;
                return;
            case 18:
                fp8 fp8Var = (fp8) this.b;
                if (fp8Var.r) {
                    f = 1.0f;
                }
                fp8Var.s = f;
                fp8Var.e();
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((zq8) this.b).x = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ss8 ss8Var = (ss8) this.b;
                if (ss8Var.getParent() != null) {
                    ((ViewGroup) ss8Var.getParent()).removeView(ss8Var);
                    return;
                }
                return;
            case 21:
                ppc ppcVar = (ppc) this.b;
                if (!ppcVar.a) {
                    ppcVar.W.w.T = true;
                    ppcVar.W.w.invalidate();
                    return;
                }
                return;
            case 22:
                ((fv8) this.b).b.V5 = null;
                return;
            case 23:
                qw8 qw8Var = (qw8) this.b;
                if (!qw8Var.F) {
                    qw8Var.setVisibility(8);
                    return;
                }
                return;
            case 24:
                sz8 sz8Var = (sz8) this.b;
                if (animator.equals(sz8Var.d)) {
                    sz8Var.d = null;
                    return;
                }
                return;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                bv8 bv8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                bv8Var.S = 1.0f;
                bv8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 26:
                ((z29) this.b).b();
                return;
            case 27:
                ((g89) this.b).h.setVisibility(8);
                return;
            case 28:
                ((Runnable) this.b).run();
                return;
            default:
                ((h99) this.b).y.c();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = ((t) obj).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                return;
            case 7:
                return;
            case 23:
                ((qw8) obj).setVisibility(0);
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
