package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.t;
import org.telegram.ui.u;
public final class j48 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public j48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((PhotoViewer) ((hj8) obj).c).B2 = null;
                return;
            case 21:
                ((mq8) obj).m1 = null;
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
                super.onAnimationEnd(animator);
                k48 k48Var = (k48) this.b;
                ImageView imageView = k48Var.c;
                k48Var.c = k48Var.d;
                k48Var.d = imageView;
                imageView.bringToFront();
                k48Var.d.setVisibility(8);
                k48Var.h = null;
                return;
            case 1:
                q68 q68Var = (q68) this.b;
                q68Var.T = null;
                q68Var.r.setText("");
                l68 l68Var = q68Var.s;
                int i = l68.n;
                l68Var.b(false);
                q68Var.setVisibility(8);
                q68Var.b0 = 0.0f;
                q68Var.h(0.0f);
                q68Var.setAlpha(0.0f);
                q68Var.j();
                return;
            case 2:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 3:
                l68 l68Var2 = (l68) ((og0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) l68Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l68Var2.e = null;
                    return;
                }
                return;
            case 4:
                sb8 sb8Var = (sb8) this.b;
                pi1 pi1Var = sb8Var.Y;
                if (pi1Var != null) {
                    if (pi1Var.getParent() != null) {
                        ((ViewGroup) sb8Var.Y.getParent()).removeView(sb8Var.Y);
                    }
                    sb8Var.Y = null;
                }
                sb8Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 5:
                sc8 sc8Var = (sc8) this.b;
                zd8 zd8Var = sc8Var.b8;
                zd8Var.invalidate();
                sc8Var.setAnimatedTop(0);
                zd8Var.v2 = true;
                View view = sc8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    sc8Var.v2.setTranslationY(((1.0f - sc8Var.getTopViewEnterProgress()) * sc8Var.v2.getLayoutParams().height) + sc8Var.I2);
                }
                zd8Var.E1 = null;
                return;
            case 6:
                TextView[] textViewArr = ((wd8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 7:
                of8 of8Var = (of8) this.b;
                if (animator.equals(of8Var.n)) {
                    of8Var.n = null;
                    return;
                }
                return;
            case 8:
                yf8 yf8Var = (yf8) ((ic7) this.b).b;
                if (animator.equals(yf8Var.d)) {
                    yf8Var.d = null;
                    return;
                }
                return;
            case 9:
                am.g3(((yf8) this.b).e, 1000L);
                return;
            case 10:
                bh8 bh8Var = (bh8) this.b;
                dh8 dh8Var = bh8Var.d0;
                dh8Var.r = null;
                boolean z5 = dh8Var.x;
                ch8[] ch8VarArr = dh8Var.n;
                if (z5) {
                    ch8VarArr[1].setVisibility(8);
                } else {
                    ch8 ch8Var = ch8VarArr[0];
                    ch8VarArr[0] = ch8VarArr[1];
                    ch8VarArr[1] = ch8Var;
                    ch8Var.setVisibility(8);
                    if (dh8Var.n[0].e == dh8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dh8Var.e = z;
                    dh8Var.h.j(1.0f, dh8Var.n[0].e);
                }
                dh8Var.s = false;
                bh8Var.V = false;
                bh8Var.U = false;
                dh8.m0(dh8Var).setEnabled(true);
                dh8Var.h.setEnabled(true);
                return;
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) ((hj8) this.b).c;
                if (photoViewer.B2 != null) {
                    w48 w48Var = new w48(this, (byte) 25);
                    photoViewer.I2 = w48Var;
                    am.g3(w48Var, 860L);
                    return;
                }
                return;
            case 12:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                i63 i63Var = photoViewer2.D1.b;
                i63Var.q();
                CropAreaView cropAreaView = i63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                f36 f36Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                f36Var.b(z2);
                f36 f36Var2 = photoViewer2.L1;
                if (f36Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    f36Var2.b(z4);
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
            case 13:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                f36 f36Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f36Var3.b(z3);
                f36 f36Var4 = photoViewer3.L1;
                if (f36Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    f36Var4.b(z4);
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
            case 14:
                ((PhotoViewer) ((wj8) this.b).q0).y3[0].setTag(null);
                return;
            case 15:
                ((xj8) this.b).d.U1.k0 = 1.0f;
                return;
            case 16:
                PhotoViewer photoViewer4 = ((xj8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 17:
                am.f3(new w48(this, (byte) 27));
                return;
            case 18:
                PhotoViewer photoViewer5 = ((sj8) this.b).c;
                if (animator.equals(photoViewer5.b8)) {
                    photoViewer5.b8 = null;
                    return;
                }
                return;
            case 19:
                tk8 tk8Var = (tk8) this.b;
                if (tk8Var.e == animator) {
                    tk8Var.c[1].setVisibility(8);
                    tk8Var.e = null;
                    return;
                }
                return;
            case 20:
                ul8 ul8Var = (ul8) this.b;
                if (ul8Var.C != null) {
                    ul8Var.C = null;
                    ul8Var.c();
                    return;
                }
                return;
            case 21:
                return;
            case 22:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    return;
                }
                return;
            case 23:
                xq8 xq8Var = (xq8) this.b;
                xq8Var.f = false;
                xq8Var.G = null;
                return;
            case 24:
                fs8 fs8Var = (fs8) this.b;
                if (fs8Var.r) {
                    f = 1.0f;
                }
                fs8Var.s = f;
                fs8Var.e();
                return;
            case 25:
                super.onAnimationEnd(animator);
                ((au8) this.b).x = null;
                return;
            case 26:
                super.onAnimationEnd(animator);
                sv8 sv8Var = (sv8) this.b;
                if (sv8Var.getParent() != null) {
                    ((ViewGroup) sv8Var.getParent()).removeView(sv8Var);
                    return;
                }
                return;
            case 27:
                psc pscVar = (psc) this.b;
                if (!pscVar.a) {
                    pscVar.W.w.T = true;
                    pscVar.W.w.invalidate();
                    return;
                }
                return;
            case 28:
                ((iy8) this.b).b.m6 = null;
                return;
            default:
                vz8 vz8Var = (vz8) this.b;
                if (!vz8Var.F) {
                    vz8Var.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                PhotoViewer photoViewer = ((t) obj).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                return;
            case 13:
                return;
            case 29:
                ((vz8) obj).setVisibility(0);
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
