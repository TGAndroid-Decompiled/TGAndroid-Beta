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
import org.telegram.ui.t;
import org.telegram.ui.u;
public final class j58 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public j58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                ((PhotoViewer) ((ah8) obj).c).E2 = null;
                return;
            case 24:
                ((sz8) obj).p1 = null;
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
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            case 1:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
            case 2:
                dc8 dc8Var = (dc8) obj;
                if (animator == dc8Var.r) {
                    dc8Var.f = dc8Var.h;
                    dc8Var.h = -1;
                    dc8Var.r = null;
                    return;
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                qd8 qd8Var = (qd8) obj;
                ImageView imageView = qd8Var.c;
                qd8Var.c = qd8Var.d;
                qd8Var.d = imageView;
                imageView.bringToFront();
                qd8Var.d.setVisibility(8);
                qd8Var.h = null;
                return;
            case 4:
                vf8 vf8Var = (vf8) obj;
                vf8Var.W = null;
                vf8Var.r.setText("");
                qf8 qf8Var = vf8Var.s;
                int i = qf8.n;
                qf8Var.b(false);
                vf8Var.setVisibility(8);
                vf8Var.e0 = 0.0f;
                vf8Var.h(0.0f);
                vf8Var.setAlpha(0.0f);
                vf8Var.j();
                return;
            case 5:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 6:
                qf8 qf8Var2 = (qf8) ((yh0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) qf8Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qf8Var2.e = null;
                    return;
                }
                return;
            case 7:
                yk8 yk8Var = (yk8) obj;
                ek1 ek1Var = yk8Var.b0;
                if (ek1Var != null) {
                    if (ek1Var.getParent() != null) {
                        ((ViewGroup) yk8Var.b0.getParent()).removeView(yk8Var.b0);
                    }
                    yk8Var.b0 = null;
                }
                yk8Var.d0 = null;
                super.onAnimationEnd(animator);
                return;
            case 8:
                yl8 yl8Var = (yl8) obj;
                fn8 fn8Var = yl8Var.E9;
                fn8Var.invalidate();
                yl8Var.setAnimatedTop(0);
                fn8Var.z2 = true;
                View view = yl8Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    yl8Var.y2.setTranslationY(((1.0f - yl8Var.getTopViewEnterProgress()) * yl8Var.y2.getLayoutParams().height) + yl8Var.L2);
                }
                fn8Var.I1 = null;
                return;
            case 9:
                TextView[] textViewArr = ((cn8) obj).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 10:
                uo8 uo8Var = (uo8) obj;
                if (animator.equals(uo8Var.n)) {
                    uo8Var.n = null;
                    return;
                }
                return;
            case 11:
                dp8 dp8Var = (dp8) ((ak7) obj).b;
                if (animator.equals(dp8Var.d)) {
                    dp8Var.d = null;
                    return;
                }
                return;
            case 12:
                an.i3(((dp8) obj).e, 1000L);
                return;
            case 13:
                hq8 hq8Var = (hq8) obj;
                jq8 jq8Var = hq8Var.h0;
                jq8Var.r = null;
                boolean z5 = jq8Var.x;
                iq8[] iq8VarArr = jq8Var.n;
                if (z5) {
                    iq8VarArr[1].setVisibility(8);
                } else {
                    iq8 iq8Var = iq8VarArr[0];
                    iq8VarArr[0] = iq8VarArr[1];
                    iq8VarArr[1] = iq8Var;
                    iq8Var.setVisibility(8);
                    if (jq8Var.n[0].e == jq8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jq8Var.e = z;
                    jq8Var.h.j(1.0f, jq8Var.n[0].e);
                }
                jq8Var.s = false;
                hq8Var.c0 = false;
                hq8Var.b0 = false;
                jq8.t0(jq8Var).setEnabled(true);
                jq8Var.h.setEnabled(true);
                return;
            case 14:
                PhotoViewer photoViewer = (PhotoViewer) ((ah8) obj).c;
                if (photoViewer.E2 != null) {
                    vp8 vp8Var = new vp8(this, (byte) 5);
                    photoViewer.L2 = vp8Var;
                    an.i3(vp8Var, 860L);
                    return;
                }
                return;
            case 15:
                t tVar = (t) obj;
                PhotoViewer photoViewer2 = tVar.b;
                u83 u83Var = photoViewer2.G1.b;
                u83Var.q();
                CropAreaView cropAreaView = u83Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.G1.b.N = true;
                photoViewer2.r6 = null;
                photoViewer2.w4 = tVar.a;
                ka6 ka6Var = photoViewer2.d0().P;
                if (photoViewer2.w4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ka6Var.b(z2);
                ka6 ka6Var2 = photoViewer2.O1;
                if (ka6Var2 != null) {
                    if (photoViewer2.w4 != 3) {
                        z4 = true;
                    }
                    ka6Var2.b(z4);
                }
                if (photoViewer2.w4 != 3) {
                    photoViewer2.b6 = 0.0f;
                }
                photoViewer2.q6 = -1;
                photoViewer2.g6 = 1.0f;
                photoViewer2.c6 = 1.0f;
                photoViewer2.e6 = 0.0f;
                photoViewer2.f6 = 0.0f;
                photoViewer2.J2(1.0f);
                photoViewer2.x2 = true;
                photoViewer2.i0.invalidate();
                return;
            case 16:
                u uVar = (u) obj;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.M1.m0.setVisibility(0);
                photoViewer3.r6 = null;
                photoViewer3.w4 = uVar.a;
                ka6 ka6Var3 = photoViewer3.d0().P;
                if (photoViewer3.w4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ka6Var3.b(z3);
                ka6 ka6Var4 = photoViewer3.O1;
                if (ka6Var4 != null) {
                    if (photoViewer3.w4 != 3) {
                        z4 = true;
                    }
                    ka6Var4.b(z4);
                }
                if (photoViewer3.w4 != 3) {
                    photoViewer3.b6 = 0.0f;
                }
                photoViewer3.q6 = -1;
                photoViewer3.g6 = 1.0f;
                photoViewer3.c6 = 1.0f;
                photoViewer3.e6 = 0.0f;
                photoViewer3.f6 = 0.0f;
                photoViewer3.J2(1.0f);
                photoViewer3.x2 = true;
                photoViewer3.i0.invalidate();
                return;
            case 17:
                ((PhotoViewer) ((ct8) obj).t0).B3[0].setTag(null);
                return;
            case 18:
                ((dt8) obj).d.X1.n0 = 1.0f;
                return;
            case 19:
                PhotoViewer photoViewer4 = ((dt8) obj).d;
                photoViewer4.X1.setVisibility(4);
                photoViewer4.X1.n0 = 1.0f;
                return;
            case 20:
                an.h3(new vp8(this, (byte) 7));
                return;
            case 21:
                PhotoViewer photoViewer5 = ((ys8) obj).c;
                if (animator.equals(photoViewer5.e8)) {
                    photoViewer5.e8 = null;
                    return;
                }
                return;
            case 22:
                xt8 xt8Var = (xt8) obj;
                if (xt8Var.e == animator) {
                    xt8Var.c[1].setVisibility(8);
                    xt8Var.e = null;
                    return;
                }
                return;
            case 23:
                yu8 yu8Var = (yu8) obj;
                if (yu8Var.C != null) {
                    yu8Var.C = null;
                    yu8Var.c();
                    return;
                }
                return;
            case 24:
                return;
            case 25:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                Runnable runnable = popupNotificationActivity.c0;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.c0 = null;
                    return;
                }
                return;
            case 26:
                d09 d09Var = (d09) obj;
                d09Var.f = false;
                d09Var.J = null;
                return;
            case 27:
                n19 n19Var = (n19) obj;
                if (n19Var.w) {
                    f = 1.0f;
                }
                n19Var.x = f;
                n19Var.e();
                return;
            case 28:
                super.onAnimationEnd(animator);
                ((i39) obj).x = null;
                return;
            default:
                super.onAnimationEnd(animator);
                y49 y49Var = (y49) obj;
                if (y49Var.getParent() != null) {
                    ((ViewGroup) y49Var.getParent()).removeView(y49Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 15:
                PhotoViewer photoViewer = ((t) this.b).b;
                photoViewer.Y0.setVisibility(0);
                photoViewer.G1.setVisibility(0);
                return;
            case 16:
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
