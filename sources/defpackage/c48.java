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
public final class c48 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public c48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((PhotoViewer) ((a98) obj).c).B2 = null;
                return;
            case 22:
                ((qr8) obj).m1 = null;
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
                e48 e48Var = (e48) this.b;
                if (animator == e48Var.r) {
                    e48Var.f = e48Var.h;
                    e48Var.h = -1;
                    e48Var.r = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                q58 q58Var = (q58) this.b;
                ImageView imageView = q58Var.c;
                q58Var.c = q58Var.d;
                q58Var.d = imageView;
                imageView.bringToFront();
                q58Var.d.setVisibility(8);
                q58Var.h = null;
                return;
            case 2:
                u78 u78Var = (u78) this.b;
                u78Var.T = null;
                u78Var.r.setText("");
                p78 p78Var = u78Var.s;
                int i = p78.n;
                p78Var.b(false);
                u78Var.setVisibility(8);
                u78Var.b0 = 0.0f;
                u78Var.h(0.0f);
                u78Var.setAlpha(0.0f);
                u78Var.j();
                return;
            case 3:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 4:
                p78 p78Var2 = (p78) ((pg0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) p78Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    p78Var2.e = null;
                    return;
                }
                return;
            case 5:
                yc8 yc8Var = (yc8) this.b;
                si1 si1Var = yc8Var.Y;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) yc8Var.Y.getParent()).removeView(yc8Var.Y);
                    }
                    yc8Var.Y = null;
                }
                yc8Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 6:
                yd8 yd8Var = (yd8) this.b;
                ff8 ff8Var = yd8Var.Z7;
                ff8Var.invalidate();
                yd8Var.setAnimatedTop(0);
                ff8Var.w2 = true;
                View view = yd8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    yd8Var.v2.setTranslationY(((1.0f - yd8Var.getTopViewEnterProgress()) * yd8Var.v2.getLayoutParams().height) + yd8Var.I2);
                }
                ff8Var.F1 = null;
                return;
            case 7:
                TextView[] textViewArr = ((cf8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 8:
                ug8 ug8Var = (ug8) this.b;
                if (animator.equals(ug8Var.n)) {
                    ug8Var.n = null;
                    return;
                }
                return;
            case 9:
                dh8 dh8Var = (dh8) ((hd7) this.b).b;
                if (animator.equals(dh8Var.d)) {
                    dh8Var.d = null;
                    return;
                }
                return;
            case 10:
                bm.g3(((dh8) this.b).e, 1000L);
                return;
            case 11:
                gi8 gi8Var = (gi8) this.b;
                ii8 ii8Var = gi8Var.e0;
                ii8Var.r = null;
                boolean z5 = ii8Var.x;
                hi8[] hi8VarArr = ii8Var.n;
                if (z5) {
                    hi8VarArr[1].setVisibility(8);
                } else {
                    hi8 hi8Var = hi8VarArr[0];
                    hi8VarArr[0] = hi8VarArr[1];
                    hi8VarArr[1] = hi8Var;
                    hi8Var.setVisibility(8);
                    if (ii8Var.n[0].e == ii8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ii8Var.e = z;
                    ii8Var.h.j(1.0f, ii8Var.n[0].e);
                }
                ii8Var.s = false;
                gi8Var.W = false;
                gi8Var.V = false;
                ii8.m0(ii8Var).setEnabled(true);
                ii8Var.h.setEnabled(true);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) ((a98) this.b).c;
                if (photoViewer.B2 != null) {
                    j38 j38Var = new j38(this, (byte) 27);
                    photoViewer.I2 = j38Var;
                    bm.g3(j38Var, 860L);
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
                e46 e46Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                e46Var.b(z2);
                e46 e46Var2 = photoViewer2.L1;
                if (e46Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    e46Var2.b(z4);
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
                e46 e46Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                e46Var3.b(z3);
                e46 e46Var4 = photoViewer3.L1;
                if (e46Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    e46Var4.b(z4);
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
                ((PhotoViewer) ((al8) this.b).q0).y3[0].setTag(null);
                return;
            case 16:
                ((bl8) this.b).d.U1.k0 = 1.0f;
                return;
            case 17:
                PhotoViewer photoViewer4 = ((bl8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 18:
                bm.f3(new j38(this, (byte) 29));
                return;
            case 19:
                PhotoViewer photoViewer5 = ((wk8) this.b).c;
                if (animator.equals(photoViewer5.b8)) {
                    photoViewer5.b8 = null;
                    return;
                }
                return;
            case 20:
                xl8 xl8Var = (xl8) this.b;
                if (xl8Var.e == animator) {
                    xl8Var.c[1].setVisibility(8);
                    xl8Var.e = null;
                    return;
                }
                return;
            case 21:
                ym8 ym8Var = (ym8) this.b;
                if (ym8Var.C != null) {
                    ym8Var.C = null;
                    ym8Var.c();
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
                bs8 bs8Var = (bs8) this.b;
                bs8Var.f = false;
                bs8Var.G = null;
                return;
            case 25:
                jt8 jt8Var = (jt8) this.b;
                if (jt8Var.r) {
                    f = 1.0f;
                }
                jt8Var.s = f;
                jt8Var.e();
                return;
            case 26:
                super.onAnimationEnd(animator);
                ((ev8) this.b).x = null;
                return;
            case 27:
                super.onAnimationEnd(animator);
                vw8 vw8Var = (vw8) this.b;
                if (vw8Var.getParent() != null) {
                    ((ViewGroup) vw8Var.getParent()).removeView(vw8Var);
                    return;
                }
                return;
            case 28:
                suc sucVar = (suc) this.b;
                if (!sucVar.a) {
                    sucVar.W.w.T = true;
                    sucVar.W.w.invalidate();
                    return;
                }
                return;
            default:
                ((nz8) this.b).b.m6 = null;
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
