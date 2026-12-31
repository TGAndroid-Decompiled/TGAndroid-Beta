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
public final class qg4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public qg4(wx5 wx5Var, RectF rectF) {
        this.a = (byte) 17;
        this.b = wx5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 25:
                ((gk6) this.b).s = null;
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
                rg4 rg4Var = (rg4) obj;
                FrameLayout frameLayout = rg4Var.b;
                i91 i91Var = (i91) rg4Var.c;
                if (i91Var.getParent() != null) {
                    frameLayout.removeView(i91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) rg4Var.d);
                return;
            case 1:
                ((oi4) obj).a();
                return;
            case 2:
                rp4 rp4Var = (rp4) obj;
                rp4Var.w = 1.0f;
                rp4Var.invalidate();
                return;
            case 3:
                super.onAnimationEnd(animator);
                vv4 vv4Var = ((qv4) obj).b;
                vv4Var.b.d = 0.0f;
                vv4Var.h0 = null;
                vv4Var.j(vv4Var.P);
                return;
            case 4:
                nw4 nw4Var = (nw4) ((wn0) obj).c;
                nw4Var.J.setVisibility(8);
                nw4Var.d.setVisibility(8);
                return;
            case 5:
                gz4 gz4Var = (gz4) obj;
                if (gz4Var.w == animator) {
                    gz4Var.w = null;
                    return;
                }
                return;
            case 6:
                xz4 xz4Var = (xz4) obj;
                if (xz4Var.F == animator) {
                    xz4Var.F = null;
                    if (!xz4Var.E) {
                        xz4Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((n05) obj).b.v1.setVisibility(8);
                return;
            case 8:
                bb5 bb5Var = (bb5) obj;
                if (bb5Var.k == animator) {
                    bb5Var.k = null;
                    if (bb5Var.e == 2) {
                        bb5Var.e();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                rd5 rd5Var = ((yc5) obj).p;
                rd5 rd5Var2 = rd5.r5;
                rd5Var.N0();
                rd5Var.b.invalidate();
                rd5Var.I1.invalidate();
                if (rd5Var.k2) {
                    rd5Var.k2 = false;
                    rd5Var.y0(true);
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                hd5 hd5Var = (hd5) obj;
                hd5Var.G = null;
                rd5 rd5Var3 = hd5Var.L;
                rd5Var3.I1.invalidate();
                rd5Var3.S3.invalidate();
                rd5Var3.b.invalidate();
                rd5Var3.B1();
                hd5Var.H.clear();
                hd5Var.I.clear();
                return;
            case 11:
                qe5 qe5Var = ((me5) obj).w0;
                if (qe5Var.A0.getParent() != null) {
                    qe5Var.a.removeView(qe5Var.A0);
                    return;
                }
                return;
            case 12:
                cf5 cf5Var = (cf5) obj;
                cf5Var.s = null;
                cf5Var.r = 1.0f;
                cf5Var.a();
                cf5Var.d();
                return;
            case 13:
                ((tg5) obj).K = null;
                return;
            case 14:
                wj5 wj5Var = (wj5) obj;
                wj5Var.D0 = 1.0f;
                wj5Var.invalidate();
                return;
            case 15:
                jt5 jt5Var = (jt5) obj;
                jt5Var.a.getPainting().c(null, jt5Var.a.getCurrentColor(), true, null);
                jt5Var.r = null;
                return;
            case 16:
                aw5 aw5Var = (aw5) obj;
                aw5Var.a = null;
                aw5Var.b = false;
                return;
            case 17:
                wx5 wx5Var = (wx5) obj;
                sx5 sx5Var = wx5Var.E;
                if (sx5Var != null) {
                    sx5Var.setProgress(1.0f);
                    wx5Var.E.invalidate();
                }
                wx5Var.y(1.0f);
                wx5Var.F0 = null;
                return;
            case 18:
                ya2 ya2Var = (ya2) obj;
                ((oz5) ya2Var.e).z1 = false;
                TextView[] textViewArr = (TextView[]) ya2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 19:
                a06 a06Var = (a06) obj;
                if (!a06Var.f) {
                    a06Var.c.setVisibility(8);
                    return;
                }
                return;
            case 20:
                super.onAnimationEnd(animator);
                h26 h26Var = (h26) obj;
                ImageView imageView = h26Var.c;
                h26Var.c = h26Var.d;
                h26Var.d = imageView;
                imageView.bringToFront();
                h26Var.d.setVisibility(8);
                h26Var.h = null;
                return;
            case 21:
                ((e66) obj).h.setVisibility(8);
                return;
            case 22:
                rg4 rg4Var2 = (rg4) obj;
                FrameLayout frameLayout2 = rg4Var2.b;
                i91 i91Var2 = (i91) rg4Var2.c;
                if (i91Var2.getParent() != null) {
                    frameLayout2.removeView(i91Var2);
                }
                frameLayout2.getViewTreeObserver().removeOnPreDrawListener((jb) rg4Var2.d);
                return;
            case 23:
                tc6 tc6Var = (tc6) obj;
                yc6 yc6Var = tc6Var.O;
                if (yc6Var != null && tc6Var.M == yc6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    tc6Var.N = ofFloat;
                    ofFloat.addUpdateListener(new c76(this, (byte) 5));
                    tc6Var.N.setStartDelay(3000L);
                    tc6Var.N.setDuration(550L);
                    tc6Var.N.setInterpolator(new LinearInterpolator());
                    tc6Var.N.start();
                    return;
                }
                return;
            case 24:
                vg6 vg6Var = (vg6) obj;
                vg6Var.H = false;
                vg6Var.F0();
                return;
            case 25:
                gk6 gk6Var = (gk6) obj;
                if (gk6Var.s != null && gk6Var.n != null) {
                    gk6Var.r.setVisibility(4);
                    gk6Var.s = null;
                    return;
                }
                return;
            case 26:
                bof bofVar = ((MediaController) obj).m0;
                if (bofVar != null) {
                    bofVar.f0();
                    return;
                }
                return;
            case 27:
                try {
                    ((bof) obj).l0();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 28:
                s87 s87Var = (s87) obj;
                s87Var.g0.h = null;
                s87Var.e(s87Var.W, s87Var.V);
                return;
            default:
                ((da7) obj).X.setVisibility(8);
                return;
        }
    }

    public qg4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
