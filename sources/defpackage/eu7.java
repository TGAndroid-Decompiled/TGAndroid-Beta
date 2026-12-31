package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.q;
import org.telegram.ui.r;
public final class eu7 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public eu7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((PhotoViewer) ((j68) obj).c).E2 = null;
                return;
            case 25:
                ((do8) obj).p1 = null;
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
        byte b = this.a;
        float f = 0.0f;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                fu7 fu7Var = (fu7) obj;
                fu7Var.f = 1.0f;
                fu7Var.invalidate();
                return;
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            case 2:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
            case 3:
                s18 s18Var = (s18) obj;
                if (animator == s18Var.r) {
                    s18Var.f = s18Var.h;
                    s18Var.h = -1;
                    s18Var.r = null;
                    return;
                }
                return;
            case 4:
                super.onAnimationEnd(animator);
                e38 e38Var = (e38) obj;
                ImageView imageView = e38Var.c;
                e38Var.c = e38Var.d;
                e38Var.d = imageView;
                imageView.bringToFront();
                e38Var.d.setVisibility(8);
                e38Var.h = null;
                return;
            case 5:
                g58 g58Var = (g58) obj;
                g58Var.W = null;
                g58Var.r.setText("");
                b58 b58Var = g58Var.s;
                int i = b58.n;
                b58Var.c(false);
                g58Var.setVisibility(8);
                g58Var.e0 = 0.0f;
                g58Var.h(0.0f);
                g58Var.setAlpha(0.0f);
                g58Var.j();
                return;
            case 6:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 7:
                b58 b58Var2 = (b58) ((zg0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) b58Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b58Var2.e = null;
                    return;
                }
                return;
            case 8:
                w98 w98Var = (w98) obj;
                ei1 ei1Var = w98Var.b0;
                if (ei1Var != null) {
                    if (ei1Var.getParent() != null) {
                        ((ViewGroup) w98Var.b0.getParent()).removeView(w98Var.b0);
                    }
                    w98Var.b0 = null;
                }
                w98Var.d0 = null;
                super.onAnimationEnd(animator);
                return;
            case 9:
                wa8 wa8Var = (wa8) obj;
                xb8 xb8Var = wa8Var.E9;
                xb8Var.invalidate();
                wa8Var.setAnimatedTop(0);
                xb8Var.z2 = true;
                View view = wa8Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    wa8Var.y2.setTranslationY(((1.0f - wa8Var.getTopViewEnterProgress()) * wa8Var.y2.getLayoutParams().height) + wa8Var.L2);
                }
                xb8Var.I1 = null;
                return;
            case 10:
                TextView[] textViewArr = ((ub8) obj).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 11:
                id8 id8Var = (id8) obj;
                if (animator.equals(id8Var.n)) {
                    id8Var.n = null;
                    return;
                }
                return;
            case 12:
                rd8 rd8Var = (rd8) ((js6) obj).b;
                if (animator.equals(rd8Var.d)) {
                    rd8Var.d = null;
                    return;
                }
                return;
            case 13:
                pm.i3(((rd8) obj).e, 1000L);
                return;
            case 14:
                ve8 ve8Var = (ve8) obj;
                xe8 xe8Var = ve8Var.h0;
                xe8Var.r = null;
                boolean z5 = xe8Var.x;
                we8[] we8VarArr = xe8Var.n;
                if (z5) {
                    we8VarArr[1].setVisibility(8);
                } else {
                    we8 we8Var = we8VarArr[0];
                    we8VarArr[0] = we8VarArr[1];
                    we8VarArr[1] = we8Var;
                    we8Var.setVisibility(8);
                    if (xe8Var.n[0].e == xe8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xe8Var.e = z;
                    xe8Var.h.j(1.0f, xe8Var.n[0].e);
                }
                xe8Var.s = false;
                ve8Var.c0 = false;
                ve8Var.b0 = false;
                xe8.s0(xe8Var).setEnabled(true);
                xe8Var.h.setEnabled(true);
                return;
            case 15:
                PhotoViewer photoViewer = (PhotoViewer) ((j68) obj).c;
                if (photoViewer.E2 != null) {
                    ke8 ke8Var = new ke8(this, (byte) 6);
                    photoViewer.L2 = ke8Var;
                    pm.i3(ke8Var, 860L);
                    return;
                }
                return;
            case 16:
                q qVar = (q) obj;
                PhotoViewer photoViewer2 = qVar.b;
                k43 k43Var = photoViewer2.G1.b;
                k43Var.q();
                CropAreaView cropAreaView = k43Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.G1.b.N = true;
                photoViewer2.r6 = null;
                photoViewer2.w4 = qVar.a;
                d16 d16Var = photoViewer2.c0().P;
                if (photoViewer2.w4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d16Var.b(z2);
                d16 d16Var2 = photoViewer2.O1;
                if (d16Var2 != null) {
                    if (photoViewer2.w4 != 3) {
                        z4 = true;
                    }
                    d16Var2.b(z4);
                }
                if (photoViewer2.w4 != 3) {
                    photoViewer2.b6 = 0.0f;
                }
                photoViewer2.q6 = -1;
                photoViewer2.g6 = 1.0f;
                photoViewer2.c6 = 1.0f;
                photoViewer2.e6 = 0.0f;
                photoViewer2.f6 = 0.0f;
                photoViewer2.K2(1.0f);
                photoViewer2.x2 = true;
                photoViewer2.i0.invalidate();
                return;
            case 17:
                r rVar = (r) obj;
                PhotoViewer photoViewer3 = rVar.b;
                photoViewer3.M1.m0.setVisibility(0);
                photoViewer3.r6 = null;
                photoViewer3.w4 = rVar.a;
                d16 d16Var3 = photoViewer3.c0().P;
                if (photoViewer3.w4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d16Var3.b(z3);
                d16 d16Var4 = photoViewer3.O1;
                if (d16Var4 != null) {
                    if (photoViewer3.w4 != 3) {
                        z4 = true;
                    }
                    d16Var4.b(z4);
                }
                if (photoViewer3.w4 != 3) {
                    photoViewer3.b6 = 0.0f;
                }
                photoViewer3.q6 = -1;
                photoViewer3.g6 = 1.0f;
                photoViewer3.c6 = 1.0f;
                photoViewer3.e6 = 0.0f;
                photoViewer3.f6 = 0.0f;
                photoViewer3.K2(1.0f);
                photoViewer3.x2 = true;
                photoViewer3.i0.invalidate();
                return;
            case 18:
                ((PhotoViewer) ((ph8) obj).t0).B3[0].setTag(null);
                return;
            case 19:
                ((qh8) obj).d.X1.n0 = 1.0f;
                return;
            case 20:
                PhotoViewer photoViewer4 = ((qh8) obj).d;
                photoViewer4.X1.setVisibility(4);
                photoViewer4.X1.n0 = 1.0f;
                return;
            case 21:
                pm.h3(new ke8(this, (byte) 8));
                return;
            case 22:
                PhotoViewer photoViewer5 = ((lh8) obj).c;
                if (animator.equals(photoViewer5.i8)) {
                    photoViewer5.i8 = null;
                    return;
                }
                return;
            case 23:
                ji8 ji8Var = (ji8) obj;
                if (ji8Var.e == animator) {
                    ji8Var.c[1].setVisibility(8);
                    ji8Var.e = null;
                    return;
                }
                return;
            case 24:
                mj8 mj8Var = (mj8) obj;
                if (mj8Var.C != null) {
                    mj8Var.C = null;
                    mj8Var.c();
                    return;
                }
                return;
            case 25:
                return;
            case 26:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                Runnable runnable = popupNotificationActivity.c0;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.c0 = null;
                    return;
                }
                return;
            case 27:
                no8 no8Var = (no8) obj;
                no8Var.f = false;
                no8Var.J = null;
                return;
            case 28:
                xp8 xp8Var = (xp8) obj;
                if (xp8Var.w) {
                    f = 1.0f;
                }
                xp8Var.x = f;
                xp8Var.e();
                return;
            default:
                super.onAnimationEnd(animator);
                ((pr8) obj).x = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 16:
                PhotoViewer photoViewer = ((q) this.b).b;
                photoViewer.Y0.setVisibility(0);
                photoViewer.G1.setVisibility(0);
                return;
            case 17:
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
