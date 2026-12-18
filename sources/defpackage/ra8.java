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
public final class ra8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ra8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((PhotoViewer) ((sf8) obj).c).E2 = null;
                return;
            case 22:
                ((jy8) obj).p1 = null;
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
                ta8 ta8Var = (ta8) this.b;
                if (animator == ta8Var.r) {
                    ta8Var.f = ta8Var.h;
                    ta8Var.h = -1;
                    ta8Var.r = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                gc8 gc8Var = (gc8) this.b;
                ImageView imageView = gc8Var.c;
                gc8Var.c = gc8Var.d;
                gc8Var.d = imageView;
                imageView.bringToFront();
                gc8Var.d.setVisibility(8);
                gc8Var.h = null;
                return;
            case 2:
                me8 me8Var = (me8) this.b;
                me8Var.W = null;
                me8Var.r.setText("");
                he8 he8Var = me8Var.s;
                int i = he8.n;
                he8Var.b(false);
                me8Var.setVisibility(8);
                me8Var.e0 = 0.0f;
                me8Var.h(0.0f);
                me8Var.setAlpha(0.0f);
                me8Var.j();
                return;
            case 3:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 4:
                he8 he8Var2 = (he8) ((ah0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) he8Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    he8Var2.e = null;
                    return;
                }
                return;
            case 5:
                qj8 qj8Var = (qj8) this.b;
                mj1 mj1Var = qj8Var.b0;
                if (mj1Var != null) {
                    if (mj1Var.getParent() != null) {
                        ((ViewGroup) qj8Var.b0.getParent()).removeView(qj8Var.b0);
                    }
                    qj8Var.b0 = null;
                }
                qj8Var.d0 = null;
                super.onAnimationEnd(animator);
                return;
            case 6:
                rk8 rk8Var = (rk8) this.b;
                xl8 xl8Var = rk8Var.v9;
                xl8Var.invalidate();
                rk8Var.setAnimatedTop(0);
                xl8Var.z2 = true;
                View view = rk8Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    rk8Var.y2.setTranslationY(((1.0f - rk8Var.getTopViewEnterProgress()) * rk8Var.y2.getLayoutParams().height) + rk8Var.L2);
                }
                xl8Var.I1 = null;
                return;
            case 7:
                TextView[] textViewArr = ((ul8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 8:
                mn8 mn8Var = (mn8) this.b;
                if (animator.equals(mn8Var.n)) {
                    mn8Var.n = null;
                    return;
                }
                return;
            case 9:
                vn8 vn8Var = (vn8) ((zi7) this.b).b;
                if (animator.equals(vn8Var.d)) {
                    vn8Var.d = null;
                    return;
                }
                return;
            case 10:
                cm.g3(((vn8) this.b).e, 1000L);
                return;
            case 11:
                yo8 yo8Var = (yo8) this.b;
                ap8 ap8Var = yo8Var.h0;
                ap8Var.r = null;
                boolean z5 = ap8Var.x;
                zo8[] zo8VarArr = ap8Var.n;
                if (z5) {
                    zo8VarArr[1].setVisibility(8);
                } else {
                    zo8 zo8Var = zo8VarArr[0];
                    zo8VarArr[0] = zo8VarArr[1];
                    zo8VarArr[1] = zo8Var;
                    zo8Var.setVisibility(8);
                    if (ap8Var.n[0].e == ap8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ap8Var.e = z;
                    ap8Var.h.j(1.0f, ap8Var.n[0].e);
                }
                ap8Var.s = false;
                yo8Var.c0 = false;
                yo8Var.b0 = false;
                ap8.s0(ap8Var).setEnabled(true);
                ap8Var.h.setEnabled(true);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) ((sf8) this.b).c;
                if (photoViewer.E2 != null) {
                    p88 p88Var = new p88(this, (byte) 29);
                    photoViewer.L2 = p88Var;
                    cm.g3(p88Var, 860L);
                    return;
                }
                return;
            case 13:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                z73 z73Var = photoViewer2.G1.b;
                z73Var.q();
                CropAreaView cropAreaView = z73Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.G1.b.N = true;
                photoViewer2.r6 = null;
                photoViewer2.w4 = tVar.a;
                k96 k96Var = photoViewer2.c0().P;
                if (photoViewer2.w4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                k96Var.b(z2);
                k96 k96Var2 = photoViewer2.O1;
                if (k96Var2 != null) {
                    if (photoViewer2.w4 != 3) {
                        z4 = true;
                    }
                    k96Var2.b(z4);
                }
                if (photoViewer2.w4 != 3) {
                    photoViewer2.b6 = 0.0f;
                }
                photoViewer2.q6 = -1;
                photoViewer2.g6 = 1.0f;
                photoViewer2.c6 = 1.0f;
                photoViewer2.e6 = 0.0f;
                photoViewer2.f6 = 0.0f;
                photoViewer2.I2(1.0f);
                photoViewer2.x2 = true;
                photoViewer2.i0.invalidate();
                return;
            case 14:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.M1.m0.setVisibility(0);
                photoViewer3.r6 = null;
                photoViewer3.w4 = uVar.a;
                k96 k96Var3 = photoViewer3.c0().P;
                if (photoViewer3.w4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                k96Var3.b(z3);
                k96 k96Var4 = photoViewer3.O1;
                if (k96Var4 != null) {
                    if (photoViewer3.w4 != 3) {
                        z4 = true;
                    }
                    k96Var4.b(z4);
                }
                if (photoViewer3.w4 != 3) {
                    photoViewer3.b6 = 0.0f;
                }
                photoViewer3.q6 = -1;
                photoViewer3.g6 = 1.0f;
                photoViewer3.c6 = 1.0f;
                photoViewer3.e6 = 0.0f;
                photoViewer3.f6 = 0.0f;
                photoViewer3.I2(1.0f);
                photoViewer3.x2 = true;
                photoViewer3.i0.invalidate();
                return;
            case 15:
                ((PhotoViewer) ((tr8) this.b).t0).B3[0].setTag(null);
                return;
            case 16:
                ((ur8) this.b).d.X1.n0 = 1.0f;
                return;
            case 17:
                PhotoViewer photoViewer4 = ((ur8) this.b).d;
                photoViewer4.X1.setVisibility(4);
                photoViewer4.X1.n0 = 1.0f;
                return;
            case 18:
                cm.f3(new pr8(this, (byte) 1));
                return;
            case 19:
                PhotoViewer photoViewer5 = ((or8) this.b).c;
                if (animator.equals(photoViewer5.e8)) {
                    photoViewer5.e8 = null;
                    return;
                }
                return;
            case 20:
                os8 os8Var = (os8) this.b;
                if (os8Var.e == animator) {
                    os8Var.c[1].setVisibility(8);
                    os8Var.e = null;
                    return;
                }
                return;
            case 21:
                qt8 qt8Var = (qt8) this.b;
                if (qt8Var.C != null) {
                    qt8Var.C = null;
                    qt8Var.c();
                    return;
                }
                return;
            case 22:
                return;
            case 23:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.c0;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.c0 = null;
                    return;
                }
                return;
            case 24:
                uy8 uy8Var = (uy8) this.b;
                uy8Var.f = false;
                uy8Var.J = null;
                return;
            case 25:
                d09 d09Var = (d09) this.b;
                if (d09Var.w) {
                    f = 1.0f;
                }
                d09Var.x = f;
                d09Var.e();
                return;
            case 26:
                super.onAnimationEnd(animator);
                ((z19) this.b).x = null;
                return;
            case 27:
                super.onAnimationEnd(animator);
                q39 q39Var = (q39) this.b;
                if (q39Var.getParent() != null) {
                    ((ViewGroup) q39Var.getParent()).removeView(q39Var);
                    return;
                }
                return;
            case 28:
                c5d c5dVar = (c5d) this.b;
                if (!c5dVar.a) {
                    c5dVar.c0.w.W = true;
                    c5dVar.c0.w.invalidate();
                    return;
                }
                return;
            default:
                ((i69) this.b).b.p6 = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 13:
                PhotoViewer photoViewer = ((t) this.b).b;
                photoViewer.Y0.setVisibility(0);
                photoViewer.G1.setVisibility(0);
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
