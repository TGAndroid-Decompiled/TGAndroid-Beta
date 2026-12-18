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
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class g15 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public g15(y56 y56Var, RectF rectF) {
        this.a = (byte) 14;
        this.b = y56Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                ((fs6) this.b).s = null;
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
                super.onAnimationEnd(animator);
                m15 m15Var = ((h15) obj).b;
                m15Var.b.d = 0.0f;
                m15Var.h0 = null;
                m15Var.j(m15Var.P);
                return;
            case 1:
                e25 e25Var = (e25) ((co0) obj).c;
                e25Var.J.setVisibility(8);
                e25Var.d.setVisibility(8);
                return;
            case 2:
                u45 u45Var = (u45) obj;
                if (u45Var.w == animator) {
                    u45Var.w = null;
                    return;
                }
                return;
            case 3:
                m55 m55Var = (m55) obj;
                if (m55Var.F == animator) {
                    m55Var.F = null;
                    if (!m55Var.E) {
                        m55Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((b65) obj).b.u1.setVisibility(8);
                return;
            case 5:
                zg5 zg5Var = (zg5) obj;
                if (zg5Var.k == animator) {
                    zg5Var.k = null;
                    if (zg5Var.e == 2) {
                        zg5Var.e();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                rk5 rk5Var = ((uj5) obj).p;
                rk5 rk5Var2 = rk5.r5;
                rk5Var.M0();
                rk5Var.b.invalidate();
                rk5Var.I1.invalidate();
                if (rk5Var.k2) {
                    rk5Var.k2 = false;
                    rk5Var.x0(true);
                    return;
                }
                return;
            case 7:
                super.onAnimationEnd(animator);
                hk5 hk5Var = (hk5) obj;
                hk5Var.G = null;
                rk5 rk5Var3 = hk5Var.L;
                rk5Var3.I1.invalidate();
                rk5Var3.S3.invalidate();
                rk5Var3.b.invalidate();
                rk5Var3.A1();
                hk5Var.H.clear();
                hk5Var.I.clear();
                return;
            case 8:
                rl5 rl5Var = ((nl5) obj).w0;
                if (rl5Var.A0.getParent() != null) {
                    rl5Var.a.removeView(rl5Var.A0);
                    return;
                }
                return;
            case 9:
                fm5 fm5Var = (fm5) obj;
                fm5Var.s = null;
                fm5Var.r = 1.0f;
                fm5Var.a();
                fm5Var.d();
                return;
            case 10:
                ((fo5) obj).K = null;
                return;
            case 11:
                pr5 pr5Var = (pr5) obj;
                pr5Var.D0 = 1.0f;
                pr5Var.invalidate();
                return;
            case 12:
                i16 i16Var = (i16) obj;
                i16Var.a.getPainting().c(null, i16Var.a.getCurrentColor(), true, null);
                i16Var.r = null;
                return;
            case 13:
                x36 x36Var = (x36) obj;
                x36Var.a = null;
                x36Var.b = false;
                return;
            case 14:
                y56 y56Var = (y56) obj;
                u56 u56Var = y56Var.E;
                if (u56Var != null) {
                    u56Var.setProgress(1.0f);
                    y56Var.E.invalidate();
                }
                y56Var.y(1.0f);
                y56Var.F0 = null;
                return;
            case 15:
                ud2 ud2Var = (ud2) obj;
                ((v76) ud2Var.e).z1 = false;
                TextView[] textViewArr = (TextView[]) ud2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 16:
                h86 h86Var = (h86) obj;
                if (!h86Var.f) {
                    h86Var.c.setVisibility(8);
                    return;
                }
                return;
            case 17:
                super.onAnimationEnd(animator);
                pa6 pa6Var = (pa6) obj;
                ImageView imageView = pa6Var.c;
                pa6Var.c = pa6Var.d;
                pa6Var.d = imageView;
                imageView.bringToFront();
                pa6Var.d.setVisibility(8);
                pa6Var.h = null;
                return;
            case 18:
                ((me6) obj).h.setVisibility(8);
                return;
            case 19:
                pl4 pl4Var = (pl4) obj;
                FrameLayout frameLayout = pl4Var.b;
                ea1 ea1Var = (ea1) pl4Var.c;
                if (ea1Var.getParent() != null) {
                    frameLayout.removeView(ea1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) pl4Var.d);
                return;
            case 20:
                hl6 hl6Var = (hl6) obj;
                ml6 ml6Var = hl6Var.O;
                if (ml6Var != null && hl6Var.M == ml6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hl6Var.N = ofFloat;
                    ofFloat.addUpdateListener(new yk6(this, (byte) 3));
                    hl6Var.N.setStartDelay(3000L);
                    hl6Var.N.setDuration(550L);
                    hl6Var.N.setInterpolator(new LinearInterpolator());
                    hl6Var.N.start();
                    return;
                }
                return;
            case 21:
                vo6 vo6Var = (vo6) obj;
                vo6Var.H = false;
                vo6Var.G0();
                return;
            case 22:
                fs6 fs6Var = (fs6) obj;
                if (fs6Var.s != null && fs6Var.n != null) {
                    fs6Var.r.setVisibility(4);
                    fs6Var.s = null;
                    return;
                }
                return;
            case 23:
                b0d b0dVar = ((MediaController) obj).m0;
                if (b0dVar != null) {
                    b0dVar.f0();
                    return;
                }
                return;
            case 24:
                try {
                    ((b0d) obj).l0();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 25:
                ph7 ph7Var = (ph7) obj;
                ph7Var.g0.h = null;
                ph7Var.e(ph7Var.W, ph7Var.V);
                return;
            case 26:
                ((ej7) obj).X.setVisibility(8);
                return;
            case 27:
                d38 d38Var = (d38) obj;
                d38Var.f = 1.0f;
                d38Var.invalidate();
                return;
            case 28:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            default:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
        }
    }

    public g15(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
