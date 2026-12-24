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
public final class o58 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public o58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                ((PhotoViewer) ((fh8) obj).c).E2 = null;
                return;
            case 24:
                ((wz8) obj).p1 = null;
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
                hc8 hc8Var = (hc8) obj;
                if (animator == hc8Var.r) {
                    hc8Var.f = hc8Var.h;
                    hc8Var.h = -1;
                    hc8Var.r = null;
                    return;
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                vd8 vd8Var = (vd8) obj;
                ImageView imageView = vd8Var.c;
                vd8Var.c = vd8Var.d;
                vd8Var.d = imageView;
                imageView.bringToFront();
                vd8Var.d.setVisibility(8);
                vd8Var.h = null;
                return;
            case 4:
                ag8 ag8Var = (ag8) obj;
                ag8Var.W = null;
                ag8Var.r.setText("");
                vf8 vf8Var = ag8Var.s;
                int i = vf8.n;
                vf8Var.b(false);
                ag8Var.setVisibility(8);
                ag8Var.e0 = 0.0f;
                ag8Var.h(0.0f);
                ag8Var.setAlpha(0.0f);
                ag8Var.j();
                return;
            case 5:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 6:
                vf8 vf8Var2 = (vf8) ((bi0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) vf8Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    vf8Var2.e = null;
                    return;
                }
                return;
            case 7:
                dl8 dl8Var = (dl8) obj;
                kk1 kk1Var = dl8Var.b0;
                if (kk1Var != null) {
                    if (kk1Var.getParent() != null) {
                        ((ViewGroup) dl8Var.b0.getParent()).removeView(dl8Var.b0);
                    }
                    dl8Var.b0 = null;
                }
                dl8Var.d0 = null;
                super.onAnimationEnd(animator);
                return;
            case 8:
                dm8 dm8Var = (dm8) obj;
                jn8 jn8Var = dm8Var.E9;
                jn8Var.invalidate();
                dm8Var.setAnimatedTop(0);
                jn8Var.z2 = true;
                View view = dm8Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    dm8Var.y2.setTranslationY(((1.0f - dm8Var.getTopViewEnterProgress()) * dm8Var.y2.getLayoutParams().height) + dm8Var.L2);
                }
                jn8Var.I1 = null;
                return;
            case 9:
                TextView[] textViewArr = ((gn8) obj).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 10:
                yo8 yo8Var = (yo8) obj;
                if (animator.equals(yo8Var.n)) {
                    yo8Var.n = null;
                    return;
                }
                return;
            case 11:
                hp8 hp8Var = (hp8) ((kk7) obj).b;
                if (animator.equals(hp8Var.d)) {
                    hp8Var.d = null;
                    return;
                }
                return;
            case 12:
                cn.h3(((hp8) obj).e, 1000L);
                return;
            case 13:
                mq8 mq8Var = (mq8) obj;
                oq8 oq8Var = mq8Var.h0;
                oq8Var.r = null;
                boolean z5 = oq8Var.x;
                nq8[] nq8VarArr = oq8Var.n;
                if (z5) {
                    nq8VarArr[1].setVisibility(8);
                } else {
                    nq8 nq8Var = nq8VarArr[0];
                    nq8VarArr[0] = nq8VarArr[1];
                    nq8VarArr[1] = nq8Var;
                    nq8Var.setVisibility(8);
                    if (oq8Var.n[0].e == oq8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    oq8Var.e = z;
                    oq8Var.h.j(1.0f, oq8Var.n[0].e);
                }
                oq8Var.s = false;
                mq8Var.c0 = false;
                mq8Var.b0 = false;
                oq8.s0(oq8Var).setEnabled(true);
                oq8Var.h.setEnabled(true);
                return;
            case 14:
                PhotoViewer photoViewer = (PhotoViewer) ((fh8) obj).c;
                if (photoViewer.E2 != null) {
                    aq8 aq8Var = new aq8(this, (byte) 5);
                    photoViewer.L2 = aq8Var;
                    cn.h3(aq8Var, 860L);
                    return;
                }
                return;
            case 15:
                t tVar = (t) obj;
                PhotoViewer photoViewer2 = tVar.b;
                d93 d93Var = photoViewer2.G1.b;
                d93Var.q();
                CropAreaView cropAreaView = d93Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.G1.b.N = true;
                photoViewer2.r6 = null;
                photoViewer2.w4 = tVar.a;
                sa6 sa6Var = photoViewer2.d0().P;
                if (photoViewer2.w4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sa6Var.b(z2);
                sa6 sa6Var2 = photoViewer2.O1;
                if (sa6Var2 != null) {
                    if (photoViewer2.w4 != 3) {
                        z4 = true;
                    }
                    sa6Var2.b(z4);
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
                sa6 sa6Var3 = photoViewer3.d0().P;
                if (photoViewer3.w4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sa6Var3.b(z3);
                sa6 sa6Var4 = photoViewer3.O1;
                if (sa6Var4 != null) {
                    if (photoViewer3.w4 != 3) {
                        z4 = true;
                    }
                    sa6Var4.b(z4);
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
                ((PhotoViewer) ((gt8) obj).t0).B3[0].setTag(null);
                return;
            case 18:
                ((ht8) obj).d.X1.n0 = 1.0f;
                return;
            case 19:
                PhotoViewer photoViewer4 = ((ht8) obj).d;
                photoViewer4.X1.setVisibility(4);
                photoViewer4.X1.n0 = 1.0f;
                return;
            case 20:
                cn.g3(new aq8(this, (byte) 7));
                return;
            case 21:
                PhotoViewer photoViewer5 = ((ct8) obj).c;
                if (animator.equals(photoViewer5.e8)) {
                    photoViewer5.e8 = null;
                    return;
                }
                return;
            case 22:
                bu8 bu8Var = (bu8) obj;
                if (bu8Var.e == animator) {
                    bu8Var.c[1].setVisibility(8);
                    bu8Var.e = null;
                    return;
                }
                return;
            case 23:
                cv8 cv8Var = (cv8) obj;
                if (cv8Var.C != null) {
                    cv8Var.C = null;
                    cv8Var.c();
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
                h09 h09Var = (h09) obj;
                h09Var.f = false;
                h09Var.J = null;
                return;
            case 27:
                q19 q19Var = (q19) obj;
                if (q19Var.w) {
                    f = 1.0f;
                }
                q19Var.x = f;
                q19Var.e();
                return;
            case 28:
                super.onAnimationEnd(animator);
                ((m39) obj).x = null;
                return;
            default:
                super.onAnimationEnd(animator);
                d59 d59Var = (d59) obj;
                if (d59Var.getParent() != null) {
                    ((ViewGroup) d59Var.getParent()).removeView(d59Var);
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
