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
public final class a58 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public a58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                ((PhotoViewer) ((fg8) obj).c).E2 = null;
                return;
            case 24:
                ((xy8) obj).p1 = null;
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
                ib8 ib8Var = (ib8) obj;
                if (animator == ib8Var.r) {
                    ib8Var.f = ib8Var.h;
                    ib8Var.h = -1;
                    ib8Var.r = null;
                    return;
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                vc8 vc8Var = (vc8) obj;
                ImageView imageView = vc8Var.c;
                vc8Var.c = vc8Var.d;
                vc8Var.d = imageView;
                imageView.bringToFront();
                vc8Var.d.setVisibility(8);
                vc8Var.h = null;
                return;
            case 4:
                af8 af8Var = (af8) obj;
                af8Var.W = null;
                af8Var.r.setText("");
                ve8 ve8Var = af8Var.s;
                int i = ve8.n;
                ve8Var.b(false);
                af8Var.setVisibility(8);
                af8Var.e0 = 0.0f;
                af8Var.h(0.0f);
                af8Var.setAlpha(0.0f);
                af8Var.j();
                return;
            case 5:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 6:
                ve8 ve8Var2 = (ve8) ((bi0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) ve8Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ve8Var2.e = null;
                    return;
                }
                return;
            case 7:
                ck8 ck8Var = (ck8) obj;
                ik1 ik1Var = ck8Var.b0;
                if (ik1Var != null) {
                    if (ik1Var.getParent() != null) {
                        ((ViewGroup) ck8Var.b0.getParent()).removeView(ck8Var.b0);
                    }
                    ck8Var.b0 = null;
                }
                ck8Var.d0 = null;
                super.onAnimationEnd(animator);
                return;
            case 8:
                dl8 dl8Var = (dl8) obj;
                jm8 jm8Var = dl8Var.E9;
                jm8Var.invalidate();
                dl8Var.setAnimatedTop(0);
                jm8Var.z2 = true;
                View view = dl8Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    dl8Var.y2.setTranslationY(((1.0f - dl8Var.getTopViewEnterProgress()) * dl8Var.y2.getLayoutParams().height) + dl8Var.L2);
                }
                jm8Var.I1 = null;
                return;
            case 9:
                TextView[] textViewArr = ((gm8) obj).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                return;
            case 10:
                yn8 yn8Var = (yn8) obj;
                if (animator.equals(yn8Var.n)) {
                    yn8Var.n = null;
                    return;
                }
                return;
            case 11:
                ho8 ho8Var = (ho8) ((vj7) obj).b;
                if (animator.equals(ho8Var.d)) {
                    ho8Var.d = null;
                    return;
                }
                return;
            case 12:
                cn.h3(((ho8) obj).e, 1000L);
                return;
            case 13:
                mp8 mp8Var = (mp8) obj;
                op8 op8Var = mp8Var.h0;
                op8Var.r = null;
                boolean z5 = op8Var.x;
                np8[] np8VarArr = op8Var.n;
                if (z5) {
                    np8VarArr[1].setVisibility(8);
                } else {
                    np8 np8Var = np8VarArr[0];
                    np8VarArr[0] = np8VarArr[1];
                    np8VarArr[1] = np8Var;
                    np8Var.setVisibility(8);
                    if (op8Var.n[0].e == op8Var.h.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    op8Var.e = z;
                    op8Var.h.j(1.0f, op8Var.n[0].e);
                }
                op8Var.s = false;
                mp8Var.c0 = false;
                mp8Var.b0 = false;
                op8.s0(op8Var).setEnabled(true);
                op8Var.h.setEnabled(true);
                return;
            case 14:
                PhotoViewer photoViewer = (PhotoViewer) ((fg8) obj).c;
                if (photoViewer.E2 != null) {
                    uo8 uo8Var = new uo8(this, (byte) 7);
                    photoViewer.L2 = uo8Var;
                    cn.h3(uo8Var, 860L);
                    return;
                }
                return;
            case 15:
                t tVar = (t) obj;
                PhotoViewer photoViewer2 = tVar.b;
                b93 b93Var = photoViewer2.G1.b;
                b93Var.q();
                CropAreaView cropAreaView = b93Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.G1.b.N = true;
                photoViewer2.r6 = null;
                photoViewer2.w4 = tVar.a;
                pa6 pa6Var = photoViewer2.d0().P;
                if (photoViewer2.w4 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pa6Var.b(z2);
                pa6 pa6Var2 = photoViewer2.O1;
                if (pa6Var2 != null) {
                    if (photoViewer2.w4 != 3) {
                        z4 = true;
                    }
                    pa6Var2.b(z4);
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
                pa6 pa6Var3 = photoViewer3.d0().P;
                if (photoViewer3.w4 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pa6Var3.b(z3);
                pa6 pa6Var4 = photoViewer3.O1;
                if (pa6Var4 != null) {
                    if (photoViewer3.w4 != 3) {
                        z4 = true;
                    }
                    pa6Var4.b(z4);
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
                ((PhotoViewer) ((gs8) obj).t0).B3[0].setTag(null);
                return;
            case 18:
                ((hs8) obj).d.X1.n0 = 1.0f;
                return;
            case 19:
                PhotoViewer photoViewer4 = ((hs8) obj).d;
                photoViewer4.X1.setVisibility(4);
                photoViewer4.X1.n0 = 1.0f;
                return;
            case 20:
                cn.g3(new uo8(this, (byte) 9));
                return;
            case 21:
                PhotoViewer photoViewer5 = ((cs8) obj).c;
                if (animator.equals(photoViewer5.e8)) {
                    photoViewer5.e8 = null;
                    return;
                }
                return;
            case 22:
                bt8 bt8Var = (bt8) obj;
                if (bt8Var.e == animator) {
                    bt8Var.c[1].setVisibility(8);
                    bt8Var.e = null;
                    return;
                }
                return;
            case 23:
                cu8 cu8Var = (cu8) obj;
                if (cu8Var.C != null) {
                    cu8Var.C = null;
                    cu8Var.c();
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
                iz8 iz8Var = (iz8) obj;
                iz8Var.f = false;
                iz8Var.J = null;
                return;
            case 27:
                r09 r09Var = (r09) obj;
                if (r09Var.w) {
                    f = 1.0f;
                }
                r09Var.x = f;
                r09Var.e();
                return;
            case 28:
                super.onAnimationEnd(animator);
                ((m29) obj).x = null;
                return;
            default:
                super.onAnimationEnd(animator);
                e49 e49Var = (e49) obj;
                if (e49Var.getParent() != null) {
                    ((ViewGroup) e49Var.getParent()).removeView(e49Var);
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
