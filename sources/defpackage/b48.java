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
public final class b48 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public b48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((PhotoViewer) ((z88) obj).c).B2 = null;
                return;
            case 22:
                ((pr8) obj).m1 = null;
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
                d48 d48Var = (d48) this.b;
                if (animator == d48Var.r) {
                    d48Var.f = d48Var.h;
                    d48Var.h = -1;
                    d48Var.r = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                p58 p58Var = (p58) this.b;
                ImageView imageView = p58Var.c;
                p58Var.c = p58Var.d;
                p58Var.d = imageView;
                imageView.bringToFront();
                p58Var.d.setVisibility(8);
                p58Var.h = null;
                return;
            case 2:
                t78 t78Var = (t78) this.b;
                t78Var.T = null;
                t78Var.r.setText("");
                o78 o78Var = t78Var.s;
                int i = o78.n;
                o78Var.b(false);
                t78Var.setVisibility(8);
                t78Var.b0 = 0.0f;
                t78Var.h(0.0f);
                t78Var.setAlpha(0.0f);
                t78Var.j();
                return;
            case 3:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 4:
                o78 o78Var2 = (o78) ((pg0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) o78Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    o78Var2.e = null;
                    return;
                }
                return;
            case 5:
                xc8 xc8Var = (xc8) this.b;
                si1 si1Var = xc8Var.Y;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) xc8Var.Y.getParent()).removeView(xc8Var.Y);
                    }
                    xc8Var.Y = null;
                }
                xc8Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 6:
                xd8 xd8Var = (xd8) this.b;
                ef8 ef8Var = xd8Var.Z7;
                ef8Var.invalidate();
                xd8Var.setAnimatedTop(0);
                ef8Var.w2 = true;
                View view = xd8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    xd8Var.v2.setTranslationY(((1.0f - xd8Var.getTopViewEnterProgress()) * xd8Var.v2.getLayoutParams().height) + xd8Var.I2);
                }
                ef8Var.F1 = null;
                return;
            case 7:
                TextView[] textViewArr = ((bf8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 8:
                tg8 tg8Var = (tg8) this.b;
                if (animator.equals(tg8Var.n)) {
                    tg8Var.n = null;
                    return;
                }
                return;
            case 9:
                ch8 ch8Var = (ch8) ((gd7) this.b).b;
                if (animator.equals(ch8Var.d)) {
                    ch8Var.d = null;
                    return;
                }
                return;
            case 10:
                bm.g3(((ch8) this.b).e, 1000L);
                return;
            case 11:
                fi8 fi8Var = (fi8) this.b;
                hi8 hi8Var = fi8Var.e0;
                hi8Var.r = null;
                boolean z5 = hi8Var.x;
                gi8[] gi8VarArr = hi8Var.n;
                if (z5) {
                    gi8VarArr[1].setVisibility(8);
                } else {
                    gi8 gi8Var = gi8VarArr[0];
                    gi8VarArr[0] = gi8VarArr[1];
                    gi8VarArr[1] = gi8Var;
                    gi8Var.setVisibility(8);
                    if (hi8Var.n[0].e == hi8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hi8Var.e = z;
                    hi8Var.h.j(1.0f, hi8Var.n[0].e);
                }
                hi8Var.s = false;
                fi8Var.W = false;
                fi8Var.V = false;
                hi8.m0(hi8Var).setEnabled(true);
                hi8Var.h.setEnabled(true);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) ((z88) this.b).c;
                if (photoViewer.B2 != null) {
                    i38 i38Var = new i38(this, (byte) 27);
                    photoViewer.I2 = i38Var;
                    bm.g3(i38Var, 860L);
                    return;
                }
                return;
            case 13:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                w63 w63Var = photoViewer2.D1.b;
                w63Var.q();
                CropAreaView cropAreaView = w63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                d46 d46Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d46Var.b(z2);
                d46 d46Var2 = photoViewer2.L1;
                if (d46Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    d46Var2.b(z4);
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
            case 14:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                d46 d46Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d46Var3.b(z3);
                d46 d46Var4 = photoViewer3.L1;
                if (d46Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    d46Var4.b(z4);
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
            case 15:
                ((PhotoViewer) ((zk8) this.b).q0).y3[0].setTag(null);
                return;
            case 16:
                ((al8) this.b).d.U1.k0 = 1.0f;
                return;
            case 17:
                PhotoViewer photoViewer4 = ((al8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 18:
                bm.f3(new i38(this, (byte) 29));
                return;
            case 19:
                PhotoViewer photoViewer5 = ((vk8) this.b).c;
                if (animator.equals(photoViewer5.b8)) {
                    photoViewer5.b8 = null;
                    return;
                }
                return;
            case 20:
                wl8 wl8Var = (wl8) this.b;
                if (wl8Var.e == animator) {
                    wl8Var.c[1].setVisibility(8);
                    wl8Var.e = null;
                    return;
                }
                return;
            case 21:
                xm8 xm8Var = (xm8) this.b;
                if (xm8Var.C != null) {
                    xm8Var.C = null;
                    xm8Var.c();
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
                as8 as8Var = (as8) this.b;
                as8Var.f = false;
                as8Var.G = null;
                return;
            case 25:
                it8 it8Var = (it8) this.b;
                if (it8Var.r) {
                    f = 1.0f;
                }
                it8Var.s = f;
                it8Var.e();
                return;
            case 26:
                super.onAnimationEnd(animator);
                ((dv8) this.b).x = null;
                return;
            case 27:
                super.onAnimationEnd(animator);
                uw8 uw8Var = (uw8) this.b;
                if (uw8Var.getParent() != null) {
                    ((ViewGroup) uw8Var.getParent()).removeView(uw8Var);
                    return;
                }
                return;
            case 28:
                quc qucVar = (quc) this.b;
                if (!qucVar.a) {
                    qucVar.W.w.T = true;
                    qucVar.W.w.invalidate();
                    return;
                }
                return;
            default:
                ((mz8) this.b).b.m6 = null;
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
