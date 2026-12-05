package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.r;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class sw4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public sw4(ny5 ny5Var, RectF rectF) {
        this.a = (byte) 11;
        this.b = ny5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 19:
                ((pk6) this.b).s = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cx4 cx4Var = (cx4) ((an0) obj).c;
                cx4Var.G.setVisibility(8);
                cx4Var.d.setVisibility(8);
                return;
            case 1:
                ((wz4) obj).b.r1.setVisibility(8);
                return;
            case 2:
                nd5 nd5Var = ((qc5) obj).p;
                nd5 nd5Var2 = nd5.o5;
                nd5Var.M0();
                nd5Var.b.invalidate();
                nd5Var.F1.invalidate();
                if (nd5Var.h2) {
                    nd5Var.h2 = false;
                    nd5Var.y0(true);
                    return;
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                dd5 dd5Var = (dd5) obj;
                dd5Var.G = null;
                nd5 nd5Var3 = dd5Var.L;
                nd5Var3.F1.invalidate();
                nd5Var3.P3.invalidate();
                nd5Var3.b.invalidate();
                nd5Var3.A1();
                dd5Var.H.clear();
                dd5Var.I.clear();
                return;
            case 4:
                ne5 ne5Var = ((je5) obj).t0;
                if (ne5Var.x0.getParent() != null) {
                    ne5Var.a.removeView(ne5Var.x0);
                    return;
                }
                return;
            case 5:
                cf5 cf5Var = (cf5) obj;
                cf5Var.s = null;
                cf5Var.r = 1.0f;
                cf5Var.a();
                cf5Var.d();
                return;
            case 6:
                ((dh5) obj).H = null;
                return;
            case 7:
                ok5 ok5Var = (ok5) obj;
                ok5Var.A0 = 1.0f;
                ok5Var.invalidate();
                return;
            case 8:
                du5 du5Var = (du5) obj;
                du5Var.a.getPainting().c(null, du5Var.a.getCurrentColor(), true, null);
                du5Var.r = null;
                return;
            case 9:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    return;
                }
                return;
            case 10:
                lw5 lw5Var = (lw5) obj;
                lw5Var.a = null;
                lw5Var.b = false;
                return;
            case 11:
                ny5 ny5Var = (ny5) obj;
                jy5 jy5Var = ny5Var.D;
                if (jy5Var != null) {
                    jy5Var.setProgress(1.0f);
                    ny5Var.D.invalidate();
                }
                ny5Var.y(1.0f);
                ny5Var.E0 = null;
                return;
            case 12:
                ec2 ec2Var = (ec2) obj;
                ((i06) ec2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) ec2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 13:
                u06 u06Var = (u06) obj;
                if (!u06Var.f) {
                    u06Var.c.setVisibility(8);
                    return;
                }
                return;
            case 14:
                super.onAnimationEnd(animator);
                b36 b36Var = (b36) obj;
                ImageView imageView = b36Var.c;
                b36Var.c = b36Var.d;
                b36Var.d = imageView;
                imageView.bringToFront();
                b36Var.d.setVisibility(8);
                b36Var.h = null;
                return;
            case 15:
                ((x66) obj).h.setVisibility(8);
                return;
            case 16:
                dh4 dh4Var = (dh4) obj;
                FrameLayout frameLayout = dh4Var.b;
                z81 z81Var = (z81) dh4Var.c;
                if (z81Var.getParent() != null) {
                    frameLayout.removeView(z81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) dh4Var.d);
                return;
            case 17:
                td6 td6Var = (td6) obj;
                yd6 yd6Var = td6Var.L;
                if (yd6Var != null && td6Var.J == yd6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    td6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new pd6(this, (byte) 0));
                    td6Var.K.setStartDelay(3000L);
                    td6Var.K.setDuration(550L);
                    td6Var.K.setInterpolator(new LinearInterpolator());
                    td6Var.K.start();
                    return;
                }
                return;
            case 18:
                gh6 gh6Var = (gh6) obj;
                gh6Var.E = false;
                gh6Var.y0();
                return;
            case 19:
                pk6 pk6Var = (pk6) obj;
                if (pk6Var.s != null && pk6Var.n != null) {
                    pk6Var.r.setVisibility(4);
                    pk6Var.s = null;
                    return;
                }
                return;
            case 20:
                bnc bncVar = ((MediaController) obj).j0;
                if (bncVar != null) {
                    bncVar.f0();
                    return;
                }
                return;
            case 21:
                try {
                    ((bnc) obj).l0();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 22:
                aa7 aa7Var = (aa7) obj;
                aa7Var.d0.h = null;
                aa7Var.e(aa7Var.T, aa7Var.S);
                return;
            case 23:
                ((nb7) obj).U.setVisibility(8);
                return;
            case 24:
                zu7 zu7Var = (zu7) obj;
                zu7Var.f = 1.0f;
                zu7Var.invalidate();
                return;
            case 25:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            case 26:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
            case 27:
                v18 v18Var = (v18) obj;
                if (animator == v18Var.r) {
                    v18Var.f = v18Var.h;
                    v18Var.h = -1;
                    v18Var.r = null;
                    return;
                }
                return;
            case 28:
                super.onAnimationEnd(animator);
                h38 h38Var = (h38) obj;
                ImageView imageView2 = h38Var.c;
                h38Var.c = h38Var.d;
                h38Var.d = imageView2;
                imageView2.bringToFront();
                h38Var.d.setVisibility(8);
                h38Var.h = null;
                return;
            default:
                n58 n58Var = (n58) obj;
                n58Var.T = null;
                n58Var.r.setText("");
                i58 i58Var = n58Var.s;
                int i = i58.n;
                i58Var.b(false);
                n58Var.setVisibility(8);
                n58Var.b0 = 0.0f;
                n58Var.h(0.0f);
                n58Var.setAlpha(0.0f);
                n58Var.j();
                return;
        }
    }

    public sw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
