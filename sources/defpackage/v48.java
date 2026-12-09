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
public final class v48 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public v48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((PhotoViewer) ((qj8) obj).c).B2 = null;
                return;
            case 21:
                ((wq8) obj).m1 = null;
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
                w48 w48Var = (w48) this.b;
                ImageView imageView = w48Var.c;
                w48Var.c = w48Var.d;
                w48Var.d = imageView;
                imageView.bringToFront();
                w48Var.d.setVisibility(8);
                w48Var.h = null;
                return;
            case 1:
                b78 b78Var = (b78) this.b;
                b78Var.T = null;
                b78Var.r.setText("");
                w68 w68Var = b78Var.s;
                int i = w68.n;
                w68Var.b(false);
                b78Var.setVisibility(8);
                b78Var.b0 = 0.0f;
                b78Var.h(0.0f);
                b78Var.setAlpha(0.0f);
                b78Var.j();
                return;
            case 2:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 3:
                w68 w68Var2 = (w68) ((og0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) w68Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w68Var2.e = null;
                    return;
                }
                return;
            case 4:
                bc8 bc8Var = (bc8) this.b;
                ri1 ri1Var = bc8Var.Y;
                if (ri1Var != null) {
                    if (ri1Var.getParent() != null) {
                        ((ViewGroup) bc8Var.Y.getParent()).removeView(bc8Var.Y);
                    }
                    bc8Var.Y = null;
                }
                bc8Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 5:
                bd8 bd8Var = (bd8) this.b;
                ie8 ie8Var = bd8Var.b8;
                ie8Var.invalidate();
                bd8Var.setAnimatedTop(0);
                ie8Var.v2 = true;
                View view = bd8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    bd8Var.v2.setTranslationY(((1.0f - bd8Var.getTopViewEnterProgress()) * bd8Var.v2.getLayoutParams().height) + bd8Var.I2);
                }
                ie8Var.E1 = null;
                return;
            case 6:
                TextView[] textViewArr = ((fe8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 7:
                xf8 xf8Var = (xf8) this.b;
                if (animator.equals(xf8Var.n)) {
                    xf8Var.n = null;
                    return;
                }
                return;
            case 8:
                hg8 hg8Var = (hg8) ((va7) this.b).b;
                if (animator.equals(hg8Var.d)) {
                    hg8Var.d = null;
                    return;
                }
                return;
            case 9:
                bm.g3(((hg8) this.b).e, 1000L);
                return;
            case 10:
                kh8 kh8Var = (kh8) this.b;
                mh8 mh8Var = kh8Var.d0;
                mh8Var.r = null;
                boolean z5 = mh8Var.x;
                lh8[] lh8VarArr = mh8Var.n;
                if (z5) {
                    lh8VarArr[1].setVisibility(8);
                } else {
                    lh8 lh8Var = lh8VarArr[0];
                    lh8VarArr[0] = lh8VarArr[1];
                    lh8VarArr[1] = lh8Var;
                    lh8Var.setVisibility(8);
                    if (mh8Var.n[0].e == mh8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mh8Var.e = z;
                    mh8Var.h.i(1.0f, mh8Var.n[0].e);
                }
                mh8Var.s = false;
                kh8Var.V = false;
                kh8Var.U = false;
                mh8.l0(mh8Var).setEnabled(true);
                mh8Var.h.setEnabled(true);
                return;
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) ((qj8) this.b).c;
                if (photoViewer.B2 != null) {
                    o28 o28Var = new o28(this, (byte) 27);
                    photoViewer.I2 = o28Var;
                    bm.g3(o28Var, 860L);
                    return;
                }
                return;
            case 12:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                k63 k63Var = photoViewer2.D1.b;
                k63Var.q();
                CropAreaView cropAreaView = k63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                h36 h36Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h36Var.b(z2);
                h36 h36Var2 = photoViewer2.L1;
                if (h36Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    h36Var2.b(z4);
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
                h36 h36Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                h36Var3.b(z3);
                h36 h36Var4 = photoViewer3.L1;
                if (h36Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    h36Var4.b(z4);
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
                ((PhotoViewer) ((fk8) this.b).q0).y3[0].setTag(null);
                return;
            case 15:
                ((gk8) this.b).d.U1.k0 = 1.0f;
                return;
            case 16:
                PhotoViewer photoViewer4 = ((gk8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 17:
                bm.f3(new o28(this, (byte) 29));
                return;
            case 18:
                PhotoViewer photoViewer5 = ((bk8) this.b).c;
                if (animator.equals(photoViewer5.b8)) {
                    photoViewer5.b8 = null;
                    return;
                }
                return;
            case 19:
                cl8 cl8Var = (cl8) this.b;
                if (cl8Var.e == animator) {
                    cl8Var.c[1].setVisibility(8);
                    cl8Var.e = null;
                    return;
                }
                return;
            case 20:
                em8 em8Var = (em8) this.b;
                if (em8Var.C != null) {
                    em8Var.C = null;
                    em8Var.c();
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
                hr8 hr8Var = (hr8) this.b;
                hr8Var.f = false;
                hr8Var.G = null;
                return;
            case 24:
                ps8 ps8Var = (ps8) this.b;
                if (ps8Var.r) {
                    f = 1.0f;
                }
                ps8Var.s = f;
                ps8Var.e();
                return;
            case 25:
                super.onAnimationEnd(animator);
                ((ku8) this.b).x = null;
                return;
            case 26:
                super.onAnimationEnd(animator);
                bw8 bw8Var = (bw8) this.b;
                if (bw8Var.getParent() != null) {
                    ((ViewGroup) bw8Var.getParent()).removeView(bw8Var);
                    return;
                }
                return;
            case 27:
                ysc yscVar = (ysc) this.b;
                if (!yscVar.a) {
                    yscVar.W.w.T = true;
                    yscVar.W.w.invalidate();
                    return;
                }
                return;
            case 28:
                ((ry8) this.b).b.m6 = null;
                return;
            default:
                e09 e09Var = (e09) this.b;
                if (!e09Var.F) {
                    e09Var.setVisibility(8);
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
                ((e09) obj).setVisibility(0);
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
