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
public final class kb8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public kb8(Object obj, byte b) {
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
                ((bo8) obj).m1 = null;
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
                TextView[] textViewArr = ((lb8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 1:
                dd8 dd8Var = (dd8) this.b;
                if (animator.equals(dd8Var.n)) {
                    dd8Var.n = null;
                    return;
                }
                return;
            case 2:
                nd8 nd8Var = (nd8) ((z87) this.b).b;
                if (animator.equals(nd8Var.d)) {
                    nd8Var.d = null;
                    return;
                }
                return;
            case 3:
                ol.e3(((nd8) this.b).e, 1000L);
                return;
            case 4:
                qe8 qe8Var = (qe8) this.b;
                se8 se8Var = qe8Var.x0;
                se8Var.r = null;
                boolean z5 = se8Var.x;
                re8[] re8VarArr = se8Var.n;
                if (z5) {
                    re8VarArr[1].setVisibility(8);
                } else {
                    re8 re8Var = re8VarArr[0];
                    re8VarArr[0] = re8VarArr[1];
                    re8VarArr[1] = re8Var;
                    re8Var.setVisibility(8);
                    if (se8Var.n[0].e == se8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    se8Var.e = z;
                    se8Var.h.i(1.0f, se8Var.n[0].e);
                }
                se8Var.s = false;
                qe8Var.s0 = false;
                qe8Var.r0 = false;
                se8.l0(se8Var).setEnabled(true);
                se8Var.h.setEnabled(true);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    v58 v58Var = new v58(this, (byte) 18);
                    photoViewer.I2 = v58Var;
                    ol.e3(v58Var, 860L);
                    return;
                }
                return;
            case 6:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                a63 a63Var = photoViewer2.D1.b;
                a63Var.q();
                CropAreaView cropAreaView = a63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                n16 n16Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n16Var.b(z2);
                n16 n16Var2 = photoViewer2.L1;
                if (n16Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    n16Var2.b(z4);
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
                n16 n16Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                n16Var3.b(z3);
                n16 n16Var4 = photoViewer3.L1;
                if (n16Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    n16Var4.b(z4);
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
                ((PhotoViewer) ((lh8) this.b).q0).y3[0].setTag(null);
                return;
            case 9:
                ((mh8) this.b).d.U1.k0 = 1.0f;
                return;
            case 10:
                PhotoViewer photoViewer4 = ((mh8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 11:
                ol.d3(new v58(this, (byte) 20));
                return;
            case 12:
                PhotoViewer photoViewer5 = ((hh8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    return;
                }
                return;
            case 13:
                gi8 gi8Var = (gi8) this.b;
                if (gi8Var.e == animator) {
                    gi8Var.c[1].setVisibility(8);
                    gi8Var.e = null;
                    return;
                }
                return;
            case 14:
                ij8 ij8Var = (ij8) this.b;
                if (ij8Var.C != null) {
                    ij8Var.C = null;
                    ij8Var.c();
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
                mo8 mo8Var = (mo8) this.b;
                mo8Var.f = false;
                mo8Var.G = null;
                return;
            case 18:
                up8 up8Var = (up8) this.b;
                if (up8Var.r) {
                    f = 1.0f;
                }
                up8Var.s = f;
                up8Var.e();
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((or8) this.b).x = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ht8 ht8Var = (ht8) this.b;
                if (ht8Var.getParent() != null) {
                    ((ViewGroup) ht8Var.getParent()).removeView(ht8Var);
                    return;
                }
                return;
            case 21:
                kqc kqcVar = (kqc) this.b;
                if (!kqcVar.a) {
                    kqcVar.W.w.T = true;
                    kqcVar.W.w.invalidate();
                    return;
                }
                return;
            case 22:
                ((vv8) this.b).b.V5 = null;
                return;
            case 23:
                hx8 hx8Var = (hx8) this.b;
                if (!hx8Var.F) {
                    hx8Var.setVisibility(8);
                    return;
                }
                return;
            case 24:
                j09 j09Var = (j09) this.b;
                if (animator.equals(j09Var.d)) {
                    j09Var.d = null;
                    return;
                }
                return;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                rv8 rv8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                rv8Var.S = 1.0f;
                rv8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 26:
                ((q39) this.b).b();
                return;
            case 27:
                ((y89) this.b).h.setVisibility(8);
                return;
            case 28:
                ((Runnable) this.b).run();
                return;
            default:
                ((y99) this.b).y.c();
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
                ((hx8) obj).setVisibility(0);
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
