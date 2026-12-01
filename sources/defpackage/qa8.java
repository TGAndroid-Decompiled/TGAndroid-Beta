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
public final class qa8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public qa8(Object obj, byte b) {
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
                ((in8) obj).m1 = null;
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
                TextView[] textViewArr = ((ra8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 1:
                jc8 jc8Var = (jc8) this.b;
                if (animator.equals(jc8Var.n)) {
                    jc8Var.n = null;
                    return;
                }
                return;
            case 2:
                tc8 tc8Var = (tc8) ((f87) this.b).b;
                if (animator.equals(tc8Var.d)) {
                    tc8Var.d = null;
                    return;
                }
                return;
            case 3:
                gl.e3(((tc8) this.b).e, 1000L);
                return;
            case 4:
                wd8 wd8Var = (wd8) this.b;
                yd8 yd8Var = wd8Var.t0;
                yd8Var.r = null;
                boolean z5 = yd8Var.x;
                xd8[] xd8VarArr = yd8Var.n;
                if (z5) {
                    xd8VarArr[1].setVisibility(8);
                } else {
                    xd8 xd8Var = xd8VarArr[0];
                    xd8VarArr[0] = xd8VarArr[1];
                    xd8VarArr[1] = xd8Var;
                    xd8Var.setVisibility(8);
                    if (yd8Var.n[0].e == yd8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yd8Var.e = z;
                    yd8Var.h.i(1.0f, yd8Var.n[0].e);
                }
                yd8Var.s = false;
                wd8Var.o0 = false;
                wd8Var.n0 = false;
                yd8.k0(yd8Var).setEnabled(true);
                yd8Var.h.setEnabled(true);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    b58 b58Var = new b58(this, (byte) 18);
                    photoViewer.I2 = b58Var;
                    gl.e3(b58Var, 860L);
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
                ((PhotoViewer) ((rg8) this.b).q0).y3[0].setTag(null);
                return;
            case 9:
                ((sg8) this.b).d.U1.k0 = 1.0f;
                return;
            case 10:
                PhotoViewer photoViewer4 = ((sg8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 11:
                gl.d3(new b58(this, (byte) 20));
                return;
            case 12:
                PhotoViewer photoViewer5 = ((ng8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    return;
                }
                return;
            case 13:
                mh8 mh8Var = (mh8) this.b;
                if (mh8Var.e == animator) {
                    mh8Var.c[1].setVisibility(8);
                    mh8Var.e = null;
                    return;
                }
                return;
            case 14:
                oi8 oi8Var = (oi8) this.b;
                if (oi8Var.C != null) {
                    oi8Var.C = null;
                    oi8Var.c();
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
                tn8 tn8Var = (tn8) this.b;
                tn8Var.f = false;
                tn8Var.G = null;
                return;
            case 18:
                bp8 bp8Var = (bp8) this.b;
                if (bp8Var.r) {
                    f = 1.0f;
                }
                bp8Var.s = f;
                bp8Var.e();
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((vq8) this.b).x = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                os8 os8Var = (os8) this.b;
                if (os8Var.getParent() != null) {
                    ((ViewGroup) os8Var.getParent()).removeView(os8Var);
                    return;
                }
                return;
            case 21:
                jpc jpcVar = (jpc) this.b;
                if (!jpcVar.a) {
                    jpcVar.W.w.T = true;
                    jpcVar.W.w.invalidate();
                    return;
                }
                return;
            case 22:
                ((bv8) this.b).b.V5 = null;
                return;
            case 23:
                mw8 mw8Var = (mw8) this.b;
                if (!mw8Var.F) {
                    mw8Var.setVisibility(8);
                    return;
                }
                return;
            case 24:
                oz8 oz8Var = (oz8) this.b;
                if (animator.equals(oz8Var.d)) {
                    oz8Var.d = null;
                    return;
                }
                return;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                xu8 xu8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                xu8Var.S = 1.0f;
                xu8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 26:
                ((v29) this.b).b();
                return;
            case 27:
                ((c89) this.b).h.setVisibility(8);
                return;
            case 28:
                ((Runnable) this.b).run();
                return;
            default:
                ((d99) this.b).y.c();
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
                ((mw8) obj).setVisibility(0);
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
