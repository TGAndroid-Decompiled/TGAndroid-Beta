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
public final class so4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public so4(g76 g76Var, RectF rectF) {
        this.a = (byte) 16;
        this.b = g76Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 24:
                ((qt6) this.b).s = null;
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
                ((zo4) obj).a();
                return;
            case 1:
                jw4 jw4Var = (jw4) obj;
                jw4Var.w = 1.0f;
                jw4Var.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                q25 q25Var = ((l25) obj).b;
                q25Var.b.d = 0.0f;
                q25Var.h0 = null;
                q25Var.j(q25Var.P);
                return;
            case 3:
                i35 i35Var = (i35) ((cp0) obj).c;
                i35Var.J.setVisibility(8);
                i35Var.d.setVisibility(8);
                return;
            case 4:
                b65 b65Var = (b65) obj;
                if (b65Var.w == animator) {
                    b65Var.w = null;
                    return;
                }
                return;
            case 5:
                t65 t65Var = (t65) obj;
                if (t65Var.F == animator) {
                    t65Var.F = null;
                    if (!t65Var.E) {
                        t65Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((j75) obj).b.u1.setVisibility(8);
                return;
            case 7:
                gi5 gi5Var = (gi5) obj;
                if (gi5Var.k == animator) {
                    gi5Var.k = null;
                    if (gi5Var.e == 2) {
                        gi5Var.e();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                yl5 yl5Var = ((cl5) obj).p;
                yl5 yl5Var2 = yl5.r5;
                yl5Var.N0();
                yl5Var.b.invalidate();
                yl5Var.I1.invalidate();
                if (yl5Var.k2) {
                    yl5Var.k2 = false;
                    yl5Var.z0(true);
                    return;
                }
                return;
            case 9:
                super.onAnimationEnd(animator);
                ol5 ol5Var = (ol5) obj;
                ol5Var.G = null;
                yl5 yl5Var3 = ol5Var.L;
                yl5Var3.I1.invalidate();
                yl5Var3.S3.invalidate();
                yl5Var3.b.invalidate();
                yl5Var3.B1();
                ol5Var.H.clear();
                ol5Var.I.clear();
                return;
            case 10:
                ym5 ym5Var = ((um5) obj).w0;
                if (ym5Var.A0.getParent() != null) {
                    ym5Var.a.removeView(ym5Var.A0);
                    return;
                }
                return;
            case 11:
                mn5 mn5Var = (mn5) obj;
                mn5Var.s = null;
                mn5Var.r = 1.0f;
                mn5Var.a();
                mn5Var.d();
                return;
            case 12:
                ((mp5) obj).K = null;
                return;
            case 13:
                ws5 ws5Var = (ws5) obj;
                ws5Var.D0 = 1.0f;
                ws5Var.invalidate();
                return;
            case 14:
                p26 p26Var = (p26) obj;
                p26Var.a.getPainting().c(null, p26Var.a.getCurrentColor(), true, null);
                p26Var.r = null;
                return;
            case 15:
                f56 f56Var = (f56) obj;
                f56Var.a = null;
                f56Var.b = false;
                return;
            case 16:
                g76 g76Var = (g76) obj;
                c76 c76Var = g76Var.E;
                if (c76Var != null) {
                    c76Var.setProgress(1.0f);
                    g76Var.E.invalidate();
                }
                g76Var.y(1.0f);
                g76Var.F0 = null;
                return;
            case 17:
                ve2 ve2Var = (ve2) obj;
                ((d96) ve2Var.e).z1 = false;
                TextView[] textViewArr = (TextView[]) ve2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 18:
                p96 p96Var = (p96) obj;
                if (!p96Var.f) {
                    p96Var.c.setVisibility(8);
                    return;
                }
                return;
            case 19:
                super.onAnimationEnd(animator);
                xb6 xb6Var = (xb6) obj;
                ImageView imageView = xb6Var.c;
                xb6Var.c = xb6Var.d;
                xb6Var.d = imageView;
                imageView.bringToFront();
                xb6Var.d.setVisibility(8);
                xb6Var.h = null;
                return;
            case 20:
                ((vf6) obj).h.setVisibility(8);
                return;
            case 21:
                tm4 tm4Var = (tm4) obj;
                FrameLayout frameLayout = tm4Var.b;
                eb1 eb1Var = (eb1) tm4Var.c;
                if (eb1Var.getParent() != null) {
                    frameLayout.removeView(eb1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) tm4Var.d);
                return;
            case 22:
                qm6 qm6Var = (qm6) obj;
                vm6 vm6Var = qm6Var.O;
                if (vm6Var != null && qm6Var.M == vm6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    qm6Var.N = ofFloat;
                    ofFloat.addUpdateListener(new bm6(this, (byte) 4));
                    qm6Var.N.setStartDelay(3000L);
                    qm6Var.N.setDuration(550L);
                    qm6Var.N.setInterpolator(new LinearInterpolator());
                    qm6Var.N.start();
                    return;
                }
                return;
            case 23:
                eq6 eq6Var = (eq6) obj;
                eq6Var.H = false;
                eq6Var.G0();
                return;
            case 24:
                qt6 qt6Var = (qt6) obj;
                if (qt6Var.s != null && qt6Var.n != null) {
                    qt6Var.r.setVisibility(4);
                    qt6Var.s = null;
                    return;
                }
                return;
            case 25:
                m2d m2dVar = ((MediaController) obj).m0;
                if (m2dVar != null) {
                    m2dVar.f0();
                    return;
                }
                return;
            case 26:
                try {
                    ((m2d) obj).l0();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 27:
                aj7 aj7Var = (aj7) obj;
                aj7Var.g0.h = null;
                aj7Var.e(aj7Var.W, aj7Var.V);
                return;
            case 28:
                ((qk7) obj).X.setVisibility(8);
                return;
            default:
                r48 r48Var = (r48) obj;
                r48Var.f = 1.0f;
                r48Var.invalidate();
                return;
        }
    }

    public so4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
