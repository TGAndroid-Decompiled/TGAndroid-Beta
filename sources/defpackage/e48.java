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
public final class e48 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public e48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((PhotoViewer) ((c98) obj).c).B2 = null;
                return;
            case 22:
                ((sr8) obj).m1 = null;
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
                g48 g48Var = (g48) this.b;
                if (animator == g48Var.r) {
                    g48Var.f = g48Var.h;
                    g48Var.h = -1;
                    g48Var.r = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                s58 s58Var = (s58) this.b;
                ImageView imageView = s58Var.c;
                s58Var.c = s58Var.d;
                s58Var.d = imageView;
                imageView.bringToFront();
                s58Var.d.setVisibility(8);
                s58Var.h = null;
                return;
            case 2:
                w78 w78Var = (w78) this.b;
                w78Var.T = null;
                w78Var.r.setText("");
                r78 r78Var = w78Var.s;
                int i = r78.n;
                r78Var.b(false);
                w78Var.setVisibility(8);
                w78Var.b0 = 0.0f;
                w78Var.h(0.0f);
                w78Var.setAlpha(0.0f);
                w78Var.j();
                return;
            case 3:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 4:
                r78 r78Var2 = (r78) ((pg0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) r78Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    r78Var2.e = null;
                    return;
                }
                return;
            case 5:
                ad8 ad8Var = (ad8) this.b;
                si1 si1Var = ad8Var.Y;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) ad8Var.Y.getParent()).removeView(ad8Var.Y);
                    }
                    ad8Var.Y = null;
                }
                ad8Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 6:
                ae8 ae8Var = (ae8) this.b;
                hf8 hf8Var = ae8Var.Z7;
                hf8Var.invalidate();
                ae8Var.setAnimatedTop(0);
                hf8Var.w2 = true;
                View view = ae8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ae8Var.v2.setTranslationY(((1.0f - ae8Var.getTopViewEnterProgress()) * ae8Var.v2.getLayoutParams().height) + ae8Var.I2);
                }
                hf8Var.F1 = null;
                return;
            case 7:
                TextView[] textViewArr = ((ef8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 8:
                wg8 wg8Var = (wg8) this.b;
                if (animator.equals(wg8Var.n)) {
                    wg8Var.n = null;
                    return;
                }
                return;
            case 9:
                fh8 fh8Var = (fh8) ((jd7) this.b).b;
                if (animator.equals(fh8Var.d)) {
                    fh8Var.d = null;
                    return;
                }
                return;
            case 10:
                bm.g3(((fh8) this.b).e, 1000L);
                return;
            case 11:
                ii8 ii8Var = (ii8) this.b;
                ki8 ki8Var = ii8Var.e0;
                ki8Var.r = null;
                boolean z5 = ki8Var.x;
                ji8[] ji8VarArr = ki8Var.n;
                if (z5) {
                    ji8VarArr[1].setVisibility(8);
                } else {
                    ji8 ji8Var = ji8VarArr[0];
                    ji8VarArr[0] = ji8VarArr[1];
                    ji8VarArr[1] = ji8Var;
                    ji8Var.setVisibility(8);
                    if (ki8Var.n[0].e == ki8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ki8Var.e = z;
                    ki8Var.h.j(1.0f, ki8Var.n[0].e);
                }
                ki8Var.s = false;
                ii8Var.W = false;
                ii8Var.V = false;
                ki8.m0(ki8Var).setEnabled(true);
                ki8Var.h.setEnabled(true);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) ((c98) this.b).c;
                if (photoViewer.B2 != null) {
                    j28 j28Var = new j28(this, (byte) 28);
                    photoViewer.I2 = j28Var;
                    bm.g3(j28Var, 860L);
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
                g46 g46Var = photoViewer2.d0().M;
                if (photoViewer2.t4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                g46Var.b(z2);
                g46 g46Var2 = photoViewer2.L1;
                if (g46Var2 != null) {
                    if (photoViewer2.t4 != 3) {
                        z4 = true;
                    }
                    g46Var2.b(z4);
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
                g46 g46Var3 = photoViewer3.d0().M;
                if (photoViewer3.t4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                g46Var3.b(z3);
                g46 g46Var4 = photoViewer3.L1;
                if (g46Var4 != null) {
                    if (photoViewer3.t4 != 3) {
                        z4 = true;
                    }
                    g46Var4.b(z4);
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
                ((PhotoViewer) ((cl8) this.b).q0).y3[0].setTag(null);
                return;
            case 16:
                ((dl8) this.b).d.U1.k0 = 1.0f;
                return;
            case 17:
                PhotoViewer photoViewer4 = ((dl8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                return;
            case 18:
                bm.f3(new il8(this, (byte) 0));
                return;
            case 19:
                PhotoViewer photoViewer5 = ((yk8) this.b).c;
                if (animator.equals(photoViewer5.b8)) {
                    photoViewer5.b8 = null;
                    return;
                }
                return;
            case 20:
                zl8 zl8Var = (zl8) this.b;
                if (zl8Var.e == animator) {
                    zl8Var.c[1].setVisibility(8);
                    zl8Var.e = null;
                    return;
                }
                return;
            case 21:
                an8 an8Var = (an8) this.b;
                if (an8Var.C != null) {
                    an8Var.C = null;
                    an8Var.c();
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
                ds8 ds8Var = (ds8) this.b;
                ds8Var.f = false;
                ds8Var.G = null;
                return;
            case 25:
                lt8 lt8Var = (lt8) this.b;
                if (lt8Var.r) {
                    f = 1.0f;
                }
                lt8Var.s = f;
                lt8Var.e();
                return;
            case 26:
                super.onAnimationEnd(animator);
                ((gv8) this.b).x = null;
                return;
            case 27:
                super.onAnimationEnd(animator);
                xw8 xw8Var = (xw8) this.b;
                if (xw8Var.getParent() != null) {
                    ((ViewGroup) xw8Var.getParent()).removeView(xw8Var);
                    return;
                }
                return;
            case 28:
                uuc uucVar = (uuc) this.b;
                if (!uucVar.a) {
                    uucVar.W.w.T = true;
                    uucVar.W.w.invalidate();
                    return;
                }
                return;
            default:
                ((pz8) this.b).b.m6 = null;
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
