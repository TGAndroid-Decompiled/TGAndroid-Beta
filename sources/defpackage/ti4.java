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
public final class ti4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ti4(g16 g16Var, RectF rectF) {
        this.a = (byte) 17;
        this.b = g16Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 25:
                ((bn6) this.b).s = null;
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
                ui4 ui4Var = (ui4) obj;
                FrameLayout frameLayout = ui4Var.b;
                t91 t91Var = (t91) ui4Var.c;
                if (t91Var.getParent() != null) {
                    frameLayout.removeView(t91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((hb) ui4Var.d);
                return;
            case 1:
                ((yk4) obj).a();
                return;
            case 2:
                es4 es4Var = (es4) obj;
                es4Var.w = 1.0f;
                es4Var.invalidate();
                return;
            case 3:
                super.onAnimationEnd(animator);
                ky4 ky4Var = ((fy4) obj).b;
                ky4Var.b.d = 0.0f;
                ky4Var.h0 = null;
                ky4Var.j(ky4Var.P);
                return;
            case 4:
                cz4 cz4Var = (cz4) ((co0) obj).c;
                cz4Var.J.setVisibility(8);
                cz4Var.d.setVisibility(8);
                return;
            case 5:
                u15 u15Var = (u15) obj;
                if (u15Var.w == animator) {
                    u15Var.w = null;
                    return;
                }
                return;
            case 6:
                m25 m25Var = (m25) obj;
                if (m25Var.F == animator) {
                    m25Var.F = null;
                    if (!m25Var.E) {
                        m25Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((c35) obj).b.v1.setVisibility(8);
                return;
            case 8:
                td5 td5Var = (td5) obj;
                if (td5Var.k == animator) {
                    td5Var.k = null;
                    if (td5Var.e == 2) {
                        td5Var.e();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                mg5 mg5Var = ((tf5) obj).p;
                mg5 mg5Var2 = mg5.r5;
                mg5Var.N0();
                mg5Var.b.invalidate();
                mg5Var.I1.invalidate();
                if (mg5Var.k2) {
                    mg5Var.k2 = false;
                    mg5Var.z0(true);
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                cg5 cg5Var = (cg5) obj;
                cg5Var.G = null;
                mg5 mg5Var3 = cg5Var.L;
                mg5Var3.I1.invalidate();
                mg5Var3.S3.invalidate();
                mg5Var3.b.invalidate();
                mg5Var3.B1();
                cg5Var.H.clear();
                cg5Var.I.clear();
                return;
            case 11:
                lh5 lh5Var = ((hh5) obj).w0;
                if (lh5Var.A0.getParent() != null) {
                    lh5Var.a.removeView(lh5Var.A0);
                    return;
                }
                return;
            case 12:
                xh5 xh5Var = (xh5) obj;
                xh5Var.s = null;
                xh5Var.r = 1.0f;
                xh5Var.a();
                xh5Var.d();
                return;
            case 13:
                ((qj5) obj).K = null;
                return;
            case 14:
                ym5 ym5Var = (ym5) obj;
                ym5Var.D0 = 1.0f;
                ym5Var.invalidate();
                return;
            case 15:
                rw5 rw5Var = (rw5) obj;
                rw5Var.a.getPainting().c(null, rw5Var.a.getCurrentColor(), true, null);
                rw5Var.r = null;
                return;
            case 16:
                jz5 jz5Var = (jz5) obj;
                jz5Var.a = null;
                jz5Var.b = false;
                return;
            case 17:
                g16 g16Var = (g16) obj;
                c16 c16Var = g16Var.E;
                if (c16Var != null) {
                    c16Var.setProgress(1.0f);
                    g16Var.E.invalidate();
                }
                g16Var.y(1.0f);
                g16Var.F0 = null;
                return;
            case 18:
                fc2 fc2Var = (fc2) obj;
                ((y26) fc2Var.e).z1 = false;
                TextView[] textViewArr = (TextView[]) fc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 19:
                k36 k36Var = (k36) obj;
                if (!k36Var.f) {
                    k36Var.c.setVisibility(8);
                    return;
                }
                return;
            case 20:
                super.onAnimationEnd(animator);
                r56 r56Var = (r56) obj;
                ImageView imageView = r56Var.c;
                r56Var.c = r56Var.d;
                r56Var.d = imageView;
                imageView.bringToFront();
                r56Var.d.setVisibility(8);
                r56Var.h = null;
                return;
            case 21:
                ((l96) obj).h.setVisibility(8);
                return;
            case 22:
                ui4 ui4Var2 = (ui4) obj;
                FrameLayout frameLayout2 = ui4Var2.b;
                t91 t91Var2 = (t91) ui4Var2.c;
                if (t91Var2.getParent() != null) {
                    frameLayout2.removeView(t91Var2);
                }
                frameLayout2.getViewTreeObserver().removeOnPreDrawListener((hb) ui4Var2.d);
                return;
            case 23:
                dg6 dg6Var = (dg6) obj;
                ig6 ig6Var = dg6Var.O;
                if (ig6Var != null && dg6Var.M == ig6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dg6Var.N = ofFloat;
                    ofFloat.addUpdateListener(new ja6(this, (byte) 5));
                    dg6Var.N.setStartDelay(3000L);
                    dg6Var.N.setDuration(550L);
                    dg6Var.N.setInterpolator(new LinearInterpolator());
                    dg6Var.N.start();
                    return;
                }
                return;
            case 24:
                qj6 qj6Var = (qj6) obj;
                qj6Var.H = false;
                qj6Var.G0();
                return;
            case 25:
                bn6 bn6Var = (bn6) obj;
                if (bn6Var.s != null && bn6Var.n != null) {
                    bn6Var.r.setVisibility(4);
                    bn6Var.s = null;
                    return;
                }
                return;
            case 26:
                ccf ccfVar = ((MediaController) obj).m0;
                if (ccfVar != null) {
                    ccfVar.f0();
                    return;
                }
                return;
            case 27:
                try {
                    ((ccf) obj).l0();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 28:
                qb7 qb7Var = (qb7) obj;
                qb7Var.g0.h = null;
                qb7Var.e(qb7Var.W, qb7Var.V);
                return;
            default:
                ((dd7) obj).X.setVisibility(8);
                return;
        }
    }

    public ti4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
