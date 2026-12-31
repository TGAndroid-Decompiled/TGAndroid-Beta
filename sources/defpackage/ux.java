package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class ux extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;
    public final Object d;

    public ux(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 8:
                this.b = true;
                return;
            case 9:
            default:
                super.onAnimationCancel(animator);
                return;
            case 10:
                this.b = true;
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        pu9 pu9Var;
        h2a h2aVar;
        byte b = this.a;
        int i = 8;
        float f2 = 1.0f;
        float f3 = 0.0f;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wx wxVar = (wx) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                wxVar.y = f2;
                if (!wxVar.n) {
                    wxVar.A();
                }
                wxVar.u();
                b1 b1Var = (b1) obj;
                if (b1Var != null) {
                    b1Var.run();
                }
                wxVar.r();
                return;
            case 1:
                wu1 wu1Var = (wu1) obj2;
                if (!this.b) {
                    Bitmap bitmap = wu1Var.a9;
                    if (bitmap != null) {
                        wu1Var.b9 = null;
                        wu1Var.c9 = null;
                        bitmap.recycle();
                        wu1Var.a9 = null;
                    }
                    hc2 hc2Var = (hc2) obj;
                    if (hc2Var != null) {
                        hc2Var.invalidate();
                    }
                    wu1Var.ac(null);
                    wu1Var.l9 = null;
                    wu1Var.q1.invalidate();
                    wu1Var.E0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                rre rreVar = ((u92) obj2).S;
                if (this.b) {
                    i = 0;
                }
                rreVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                n53 n53Var = (n53) obj2;
                n53Var.F.remove((ValueAnimator) obj);
                n53Var.a(this.b);
                return;
            case 4:
                rd5 rd5Var = (rd5) obj2;
                hc5 hc5Var = rd5Var.r4;
                qe5 qe5Var = (qe5) obj;
                if (qe5Var != null) {
                    qe5Var.f = false;
                }
                ws7.f(rd5Var.m1.a).j(rd5Var.R4);
                rd5Var.Q4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                rd5Var.V3 = f;
                rd5Var.S3.n = f;
                if (!z) {
                    rd5Var.K4.setAlpha(0);
                    rd5Var.N0();
                    if (rd5Var.W3.getParent() != null) {
                        rd5Var.b.removeView(rd5Var.W3);
                    }
                    rd5Var.W3 = null;
                    hc5Var.setVisibility(8);
                    rd5Var.X3 = false;
                    rd5Var.Q1.X = true;
                    rd5Var.T3.setVisibility(8);
                    if (rd5Var.k2) {
                        rd5Var.k2 = false;
                        rd5Var.y0(true);
                    }
                    qe5 qe5Var2 = rd5Var.N4;
                    if (qe5Var2 != null) {
                        qe5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    hc5Var.setAlpha(1.0f);
                    hc5Var.setScaleX(1.0f);
                    hc5Var.setScaleY(1.0f);
                    hc5Var.setTranslationX(0.0f);
                    hc5Var.setTranslationY(0.0f);
                }
                rd5Var.D0();
                rd5Var.b.invalidate();
                rd5Var.k1.invalidate();
                rd5Var.I1.invalidate();
                return;
            case 5:
                qe5 qe5Var3 = (qe5) obj2;
                qe5 qe5Var4 = (qe5) obj;
                qe5Var4.setScaleX(1.0f);
                qe5Var4.setScaleY(1.0f);
                qe5Var4.setAlpha(1.0f);
                if (this.b) {
                    qe5Var3.y.removeView(qe5Var4);
                    qe5Var3.e();
                }
                qe5Var4.setVisibility(8);
                return;
            case 6:
                iqa iqaVar = (iqa) obj;
                tl6 tl6Var = (tl6) obj2;
                if (!tl6Var.N && this.b) {
                    tl6Var.b2(true, true);
                }
                iqaVar.setVisibility(8);
                iqaVar.g();
                iqaVar.setX(0.0f);
                return;
            case 7:
                sn8 sn8Var = (sn8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                sn8Var.H = f2;
                sn8Var.c.invalidate();
                sn8Var.d.invalidate();
                sn8Var.e();
                kn8 kn8Var = (kn8) obj;
                if (kn8Var != null) {
                    kn8Var.run();
                    return;
                }
                return;
            case 8:
                l49 l49Var = (l49) obj2;
                if (l49Var.a0 == animator) {
                    l49Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                t49 t49Var = (t49) obj2;
                t49Var.t0();
                h59 h59Var = t49Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                h59Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((dv9) obj2).S.n0 = null;
                if (!this.b && (pu9Var = (pu9) obj) != null) {
                    pu9Var.run();
                    return;
                }
                return;
            case 11:
                ny9 ny9Var = (ny9) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                ny9Var.r = f3;
                ny9Var.H.setScaleX(pm.V1(0.8f, 1.0f, f3));
                ny9Var.H.setScaleY(pm.V1(0.8f, 1.0f, ny9Var.r));
                ny9Var.H.setAlpha(ny9Var.r);
                ny9Var.s.invalidate();
                ny9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    pm.h3(runnable);
                    return;
                }
                return;
            case 12:
                i2a i2aVar = (i2a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                i2aVar.s = f2;
                i2aVar.b.invalidate();
                i2aVar.c.invalidate();
                i2aVar.e();
                TextView textView = i2aVar.H;
                if (textView != null) {
                    textView.setAlpha(i2aVar.s);
                }
                if (i2aVar.W) {
                    i2aVar.R.invalidate();
                }
                if (!i2aVar.W && (h2aVar = i2aVar.R) != null && h2aVar.getSeekBarWaveform() != null) {
                    y2a seekBarWaveform = i2aVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = i2aVar.s;
                    hc2 hc2Var2 = seekBarWaveform.n;
                    if (hc2Var2 != null) {
                        hc2Var2.invalidate();
                    }
                }
                c2a c2aVar = (c2a) obj;
                if (c2aVar != null) {
                    c2aVar.run();
                    return;
                }
                return;
            case 13:
                kbb kbbVar = (kbb) obj2;
                t1 t1Var = kbbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                kbbVar.H = f3;
                t1Var.setAlpha(f3);
                t1Var.setScaleX(pm.V1(0.9f, 1.0f, kbbVar.H));
                t1Var.setScaleY(pm.V1(0.9f, 1.0f, kbbVar.H));
                kbbVar.b.invalidate();
                ebb ebbVar = (ebb) obj;
                if (ebbVar != null) {
                    pm.h3(ebbVar);
                    return;
                }
                return;
            case 14:
                ((neb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                l0f l0fVar = (l0f) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                l0fVar.y = f2;
                l0fVar.b.invalidate();
                l0fVar.c.invalidate();
                l0fVar.e();
                xw7 xw7Var = (xw7) obj;
                if (xw7Var != null) {
                    xw7Var.run();
                    return;
                }
                return;
        }
    }

    public ux(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public ux(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
