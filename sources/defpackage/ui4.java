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
public final class ui4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ui4(h16 h16Var, RectF rectF) {
        this.a = (byte) 17;
        this.b = h16Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 25:
                ((xn6) this.b).s = null;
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
                vi4 vi4Var = (vi4) obj;
                FrameLayout frameLayout = vi4Var.b;
                u91 u91Var = (u91) vi4Var.c;
                if (u91Var.getParent() != null) {
                    frameLayout.removeView(u91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((hb) vi4Var.d);
                return;
            case 1:
                ((zk4) obj).a();
                return;
            case 2:
                fs4 fs4Var = (fs4) obj;
                fs4Var.w = 1.0f;
                fs4Var.invalidate();
                return;
            case 3:
                super.onAnimationEnd(animator);
                ly4 ly4Var = ((gy4) obj).b;
                ly4Var.b.d = 0.0f;
                ly4Var.h0 = null;
                ly4Var.j(ly4Var.P);
                return;
            case 4:
                dz4 dz4Var = (dz4) ((co0) obj).c;
                dz4Var.J.setVisibility(8);
                dz4Var.d.setVisibility(8);
                return;
            case 5:
                v15 v15Var = (v15) obj;
                if (v15Var.w == animator) {
                    v15Var.w = null;
                    return;
                }
                return;
            case 6:
                n25 n25Var = (n25) obj;
                if (n25Var.F == animator) {
                    n25Var.F = null;
                    if (!n25Var.E) {
                        n25Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((d35) obj).b.v1.setVisibility(8);
                return;
            case 8:
                vd5 vd5Var = (vd5) obj;
                if (vd5Var.k == animator) {
                    vd5Var.k = null;
                    if (vd5Var.e == 2) {
                        vd5Var.e();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                og5 og5Var = ((vf5) obj).p;
                og5 og5Var2 = og5.r5;
                og5Var.N0();
                og5Var.b.invalidate();
                og5Var.I1.invalidate();
                if (og5Var.k2) {
                    og5Var.k2 = false;
                    og5Var.z0(true);
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                eg5 eg5Var = (eg5) obj;
                eg5Var.G = null;
                og5 og5Var3 = eg5Var.L;
                og5Var3.I1.invalidate();
                og5Var3.S3.invalidate();
                og5Var3.b.invalidate();
                og5Var3.B1();
                eg5Var.H.clear();
                eg5Var.I.clear();
                return;
            case 11:
                nh5 nh5Var = ((jh5) obj).w0;
                if (nh5Var.A0.getParent() != null) {
                    nh5Var.a.removeView(nh5Var.A0);
                    return;
                }
                return;
            case 12:
                zh5 zh5Var = (zh5) obj;
                zh5Var.s = null;
                zh5Var.r = 1.0f;
                zh5Var.a();
                zh5Var.d();
                return;
            case 13:
                ((sj5) obj).K = null;
                return;
            case 14:
                an5 an5Var = (an5) obj;
                an5Var.D0 = 1.0f;
                an5Var.invalidate();
                return;
            case 15:
                tw5 tw5Var = (tw5) obj;
                tw5Var.a.getPainting().c(null, tw5Var.a.getCurrentColor(), true, null);
                tw5Var.r = null;
                return;
            case 16:
                lz5 lz5Var = (lz5) obj;
                lz5Var.a = null;
                lz5Var.b = false;
                return;
            case 17:
                h16 h16Var = (h16) obj;
                d16 d16Var = h16Var.E;
                if (d16Var != null) {
                    d16Var.setProgress(1.0f);
                    h16Var.E.invalidate();
                }
                h16Var.y(1.0f);
                h16Var.F0 = null;
                return;
            case 18:
                gc2 gc2Var = (gc2) obj;
                ((z26) gc2Var.e).z1 = false;
                TextView[] textViewArr = (TextView[]) gc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 19:
                l36 l36Var = (l36) obj;
                if (!l36Var.f) {
                    l36Var.c.setVisibility(8);
                    return;
                }
                return;
            case 20:
                super.onAnimationEnd(animator);
                s56 s56Var = (s56) obj;
                ImageView imageView = s56Var.c;
                s56Var.c = s56Var.d;
                s56Var.d = imageView;
                imageView.bringToFront();
                s56Var.d.setVisibility(8);
                s56Var.h = null;
                return;
            case 21:
                ((p96) obj).h.setVisibility(8);
                return;
            case 22:
                vi4 vi4Var2 = (vi4) obj;
                FrameLayout frameLayout2 = vi4Var2.b;
                u91 u91Var2 = (u91) vi4Var2.c;
                if (u91Var2.getParent() != null) {
                    frameLayout2.removeView(u91Var2);
                }
                frameLayout2.getViewTreeObserver().removeOnPreDrawListener((hb) vi4Var2.d);
                return;
            case 23:
                hg6 hg6Var = (hg6) obj;
                mg6 mg6Var = hg6Var.O;
                if (mg6Var != null && hg6Var.M == mg6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hg6Var.N = ofFloat;
                    ofFloat.addUpdateListener(new na6(this, (byte) 5));
                    hg6Var.N.setStartDelay(3000L);
                    hg6Var.N.setDuration(550L);
                    hg6Var.N.setInterpolator(new LinearInterpolator());
                    hg6Var.N.start();
                    return;
                }
                return;
            case 24:
                lk6 lk6Var = (lk6) obj;
                lk6Var.H = false;
                lk6Var.G0();
                return;
            case 25:
                xn6 xn6Var = (xn6) obj;
                if (xn6Var.s != null && xn6Var.n != null) {
                    xn6Var.r.setVisibility(4);
                    xn6Var.s = null;
                    return;
                }
                return;
            case 26:
                yff yffVar = ((MediaController) obj).m0;
                if (yffVar != null) {
                    yffVar.f0();
                    return;
                }
                return;
            case 27:
                try {
                    ((yff) obj).l0();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 28:
                wc7 wc7Var = (wc7) obj;
                wc7Var.g0.h = null;
                wc7Var.e(wc7Var.W, wc7Var.V);
                return;
            default:
                ((je7) obj).X.setVisibility(8);
                return;
        }
    }

    public ui4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
