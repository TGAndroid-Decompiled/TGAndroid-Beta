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
public final class t88 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public t88(Object obj, byte b) {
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
                ((gl8) obj).q1 = null;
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
                TextView[] textViewArr = ((u88) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 1:
                ma8 ma8Var = (ma8) this.b;
                if (animator.equals(ma8Var.n)) {
                    ma8Var.n = null;
                    return;
                }
                return;
            case 2:
                wa8 wa8Var = (wa8) ((pk7) this.b).b;
                if (animator.equals(wa8Var.d)) {
                    wa8Var.d = null;
                    return;
                }
                return;
            case 3:
                hm.d3(((wa8) this.b).e, 1000L);
                return;
            case 4:
                yb8 yb8Var = (yb8) this.b;
                ac8 ac8Var = yb8Var.t0;
                ac8Var.r = null;
                boolean z5 = ac8Var.x;
                zb8[] zb8VarArr = ac8Var.n;
                if (z5) {
                    zb8VarArr[1].setVisibility(8);
                } else {
                    zb8 zb8Var = zb8VarArr[0];
                    zb8VarArr[0] = zb8VarArr[1];
                    zb8VarArr[1] = zb8Var;
                    zb8Var.setVisibility(8);
                    if (ac8Var.n[0].b == ac8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ac8Var.e = z;
                    ac8Var.h.i(1.0f, ac8Var.n[0].b);
                }
                ac8Var.s = false;
                yb8Var.o0 = false;
                yb8Var.n0 = false;
                ac8.l0(ac8Var).setEnabled(true);
                ac8Var.h.setEnabled(true);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    z48 z48Var = new z48(this, (byte) 16);
                    photoViewer.I2 = z48Var;
                    hm.d3(z48Var, 860L);
                    return;
                }
                return;
            case 6:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                i53 i53Var = photoViewer2.D1.b;
                i53Var.q();
                CropAreaView cropAreaView = i53Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                nz5 nz5Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nz5Var.b(z2);
                nz5 nz5Var2 = photoViewer2.L1;
                if (nz5Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    nz5Var2.b(z4);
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
                nz5 nz5Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                nz5Var3.b(z3);
                nz5 nz5Var4 = photoViewer3.L1;
                if (nz5Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    nz5Var4.b(z4);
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
                ((PhotoViewer) ((se8) this.b).q0).y3[0].setTag(null);
                return;
            case 9:
                ((te8) this.b).d.U1.k0 = 1.0f;
                return;
            case 10:
                PhotoViewer photoViewer4 = ((te8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 11:
                hm.c3(new z48(this, (byte) 18));
                return;
            case 12:
                PhotoViewer photoViewer5 = ((oe8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    return;
                }
                return;
            case 13:
                nf8 nf8Var = (nf8) this.b;
                if (nf8Var.e == animator) {
                    nf8Var.c[1].setVisibility(8);
                    nf8Var.e = null;
                    return;
                }
                return;
            case 14:
                og8 og8Var = (og8) this.b;
                if (og8Var.C != null) {
                    og8Var.C = null;
                    og8Var.c();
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
                rl8 rl8Var = (rl8) this.b;
                rl8Var.f = false;
                rl8Var.G = null;
                return;
            case 18:
                an8 an8Var = (an8) this.b;
                if (an8Var.r) {
                    f = 1.0f;
                }
                an8Var.s = f;
                an8Var.e();
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((vo8) this.b).x = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                mq8 mq8Var = (mq8) this.b;
                if (mq8Var.getParent() != null) {
                    ((ViewGroup) mq8Var.getParent()).removeView(mq8Var);
                    return;
                }
                return;
            case 21:
                jnc jncVar = (jnc) this.b;
                if (!jncVar.a) {
                    jncVar.W.w.T = true;
                    jncVar.W.w.invalidate();
                    return;
                }
                return;
            case 22:
                ((bt8) this.b).b.a6 = null;
                return;
            case 23:
                mu8 mu8Var = (mu8) this.b;
                if (!mu8Var.F) {
                    mu8Var.setVisibility(8);
                    return;
                }
                return;
            case 24:
                px8 px8Var = (px8) this.b;
                if (animator.equals(px8Var.d)) {
                    px8Var.d = null;
                    return;
                }
                return;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                xs8 xs8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                xs8Var.S = 1.0f;
                xs8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 26:
                ((u09) this.b).b();
                return;
            case 27:
                ((e69) this.b).h.setVisibility(8);
                return;
            case 28:
                ((Runnable) this.b).run();
                return;
            default:
                ((e79) this.b).y.c();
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
                ((mu8) obj).setVisibility(0);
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
