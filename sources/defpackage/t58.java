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
public final class t58 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public t58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((PhotoViewer) ((sa8) obj).c).B2 = null;
                return;
            case 22:
                ((it8) obj).m1 = null;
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
                v58 v58Var = (v58) this.b;
                if (animator == v58Var.r) {
                    v58Var.f = v58Var.h;
                    v58Var.h = -1;
                    v58Var.r = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                j78 j78Var = (j78) this.b;
                ImageView imageView = j78Var.c;
                j78Var.c = j78Var.d;
                j78Var.d = imageView;
                imageView.bringToFront();
                j78Var.d.setVisibility(8);
                j78Var.h = null;
                return;
            case 2:
                n98 n98Var = (n98) this.b;
                n98Var.T = null;
                n98Var.r.setText("");
                i98 i98Var = n98Var.s;
                int i = i98.n;
                i98Var.b(false);
                n98Var.setVisibility(8);
                n98Var.b0 = 0.0f;
                n98Var.h(0.0f);
                n98Var.setAlpha(0.0f);
                n98Var.j();
                return;
            case 3:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 4:
                i98 i98Var2 = (i98) ((pg0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) i98Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i98Var2.e = null;
                    return;
                }
                return;
            case 5:
                oe8 oe8Var = (oe8) this.b;
                pi1 pi1Var = oe8Var.Y;
                if (pi1Var != null) {
                    if (pi1Var.getParent() != null) {
                        ((ViewGroup) oe8Var.Y.getParent()).removeView(oe8Var.Y);
                    }
                    oe8Var.Y = null;
                }
                oe8Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 6:
                pf8 pf8Var = (pf8) this.b;
                vg8 vg8Var = pf8Var.a8;
                vg8Var.invalidate();
                pf8Var.setAnimatedTop(0);
                vg8Var.w2 = true;
                View view = pf8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    pf8Var.v2.setTranslationY(((1.0f - pf8Var.getTopViewEnterProgress()) * pf8Var.v2.getLayoutParams().height) + pf8Var.I2);
                }
                vg8Var.F1 = null;
                return;
            case 7:
                TextView[] textViewArr = ((sg8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 8:
                li8 li8Var = (li8) this.b;
                if (animator.equals(li8Var.n)) {
                    li8Var.n = null;
                    return;
                }
                return;
            case 9:
                ui8 ui8Var = (ui8) ((ke7) this.b).b;
                if (animator.equals(ui8Var.d)) {
                    ui8Var.d = null;
                    return;
                }
                return;
            case 10:
                bm.h3(((ui8) this.b).e, 1000L);
                return;
            case 11:
                xj8 xj8Var = (xj8) this.b;
                zj8 zj8Var = xj8Var.e0;
                zj8Var.r = null;
                boolean z5 = zj8Var.x;
                yj8[] yj8VarArr = zj8Var.n;
                if (z5) {
                    yj8VarArr[1].setVisibility(8);
                } else {
                    yj8 yj8Var = yj8VarArr[0];
                    yj8VarArr[0] = yj8VarArr[1];
                    yj8VarArr[1] = yj8Var;
                    yj8Var.setVisibility(8);
                    if (zj8Var.n[0].e == zj8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zj8Var.e = z;
                    zj8Var.h.j(1.0f, zj8Var.n[0].e);
                }
                zj8Var.s = false;
                xj8Var.W = false;
                xj8Var.V = false;
                zj8.l0(zj8Var).setEnabled(true);
                zj8Var.h.setEnabled(true);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) ((sa8) this.b).c;
                if (photoViewer.B2 != null) {
                    a58 a58Var = new a58(this, (byte) 27);
                    photoViewer.I2 = a58Var;
                    bm.h3(a58Var, 860L);
                    return;
                }
                return;
            case 13:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                r63 r63Var = photoViewer2.D1.b;
                r63Var.q();
                CropAreaView cropAreaView = r63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                r46 r46Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r46Var.b(z2);
                r46 r46Var2 = photoViewer2.L1;
                if (r46Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    r46Var2.b(z4);
                }
                if (photoViewer2.t4 != 3) {
                    photoViewer2.Y5 = 0.0f;
                }
                photoViewer2.n6 = -1;
                photoViewer2.d6 = 1.0f;
                photoViewer2.Z5 = 1.0f;
                photoViewer2.b6 = 0.0f;
                photoViewer2.c6 = 0.0f;
                photoViewer2.J2(1.0f);
                photoViewer2.u2 = true;
                photoViewer2.f0.invalidate();
                return;
            case 14:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                r46 r46Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                r46Var3.b(z3);
                r46 r46Var4 = photoViewer3.L1;
                if (r46Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    r46Var4.b(z4);
                }
                if (photoViewer3.t4 != 3) {
                    photoViewer3.Y5 = 0.0f;
                }
                photoViewer3.n6 = -1;
                photoViewer3.d6 = 1.0f;
                photoViewer3.Z5 = 1.0f;
                photoViewer3.b6 = 0.0f;
                photoViewer3.c6 = 0.0f;
                photoViewer3.J2(1.0f);
                photoViewer3.u2 = true;
                photoViewer3.f0.invalidate();
                return;
            case 15:
                ((PhotoViewer) ((tm8) this.b).q0).y3[0].setTag(null);
                return;
            case 16:
                ((um8) this.b).d.U1.k0 = 1.0f;
                return;
            case 17:
                PhotoViewer photoViewer4 = ((um8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 18:
                bm.g3(new a58(this, (byte) 29));
                return;
            case 19:
                PhotoViewer photoViewer5 = ((pm8) this.b).c;
                if (animator.equals(photoViewer5.b8)) {
                    photoViewer5.b8 = null;
                    return;
                }
                return;
            case 20:
                pn8 pn8Var = (pn8) this.b;
                if (pn8Var.e == animator) {
                    pn8Var.c[1].setVisibility(8);
                    pn8Var.e = null;
                    return;
                }
                return;
            case 21:
                qo8 qo8Var = (qo8) this.b;
                if (qo8Var.C != null) {
                    qo8Var.C = null;
                    qo8Var.c();
                    return;
                }
                return;
            case 22:
                return;
            case 23:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    return;
                }
                return;
            case 24:
                tt8 tt8Var = (tt8) this.b;
                tt8Var.f = false;
                tt8Var.G = null;
                return;
            case 25:
                cv8 cv8Var = (cv8) this.b;
                if (cv8Var.w) {
                    f = 1.0f;
                }
                cv8Var.x = f;
                cv8Var.e();
                return;
            case 26:
                super.onAnimationEnd(animator);
                ((xw8) this.b).x = null;
                return;
            case 27:
                super.onAnimationEnd(animator);
                my8 my8Var = (my8) this.b;
                if (my8Var.getParent() != null) {
                    ((ViewGroup) my8Var.getParent()).removeView(my8Var);
                    return;
                }
                return;
            case 28:
                byc bycVar = (byc) this.b;
                if (!bycVar.a) {
                    bycVar.W.w.T = true;
                    bycVar.W.w.invalidate();
                    return;
                }
                return;
            default:
                ((d19) this.b).b.Z5 = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 13:
                PhotoViewer photoViewer = ((t) this.b).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                return;
            case 14:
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
