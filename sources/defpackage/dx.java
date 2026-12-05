package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class dx extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;
    public final Object d;

    public dx(Object obj, Object obj2, boolean z, byte b) {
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
        dx9 dx9Var;
        c5a c5aVar;
        byte b = this.a;
        int i = 8;
        float f2 = 1.0f;
        float f3 = 0.0f;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                fx fxVar = (fx) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                fxVar.y = f2;
                if (!fxVar.n) {
                    fxVar.A();
                }
                fxVar.u();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                fxVar.r();
                return;
            case 1:
                bw1 bw1Var = (bw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = bw1Var.T8;
                    if (bitmap != null) {
                        bw1Var.U8 = null;
                        bw1Var.V8 = null;
                        bitmap.recycle();
                        bw1Var.T8 = null;
                    }
                    ld2 ld2Var = (ld2) obj;
                    if (ld2Var != null) {
                        ld2Var.invalidate();
                    }
                    bw1Var.Ob(null);
                    bw1Var.e9 = null;
                    bw1Var.m1.invalidate();
                    bw1Var.A0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                dsb dsbVar = ((ua2) obj2).O;
                if (this.b) {
                    i = 0;
                }
                dsbVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                d73 d73Var = (d73) obj2;
                d73Var.F.remove((ValueAnimator) obj);
                d73Var.a(this.b);
                return;
            case 4:
                nd5 nd5Var = (nd5) obj2;
                mb5 mb5Var = nd5Var.o4;
                ne5 ne5Var = (ne5) obj;
                if (ne5Var != null) {
                    ne5Var.f = false;
                }
                rt7.f(nd5Var.j1.a).j(nd5Var.O4);
                nd5Var.N4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                nd5Var.S3 = f;
                nd5Var.P3.n = f;
                if (!z) {
                    nd5Var.H4.setAlpha(0);
                    nd5Var.M0();
                    if (nd5Var.T3.getParent() != null) {
                        nd5Var.b.removeView(nd5Var.T3);
                    }
                    nd5Var.T3 = null;
                    mb5Var.setVisibility(8);
                    nd5Var.U3 = false;
                    nd5Var.N1.X = true;
                    nd5Var.Q3.setVisibility(8);
                    if (nd5Var.h2) {
                        nd5Var.h2 = false;
                        nd5Var.y0(true);
                    }
                    ne5 ne5Var2 = nd5Var.K4;
                    if (ne5Var2 != null) {
                        ne5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    mb5Var.setAlpha(1.0f);
                    mb5Var.setScaleX(1.0f);
                    mb5Var.setScaleY(1.0f);
                    mb5Var.setTranslationX(0.0f);
                    mb5Var.setTranslationY(0.0f);
                }
                nd5Var.D0();
                nd5Var.b.invalidate();
                nd5Var.h1.invalidate();
                nd5Var.F1.invalidate();
                return;
            case 5:
                ne5 ne5Var3 = (ne5) obj2;
                ne5 ne5Var4 = (ne5) obj;
                ne5Var4.setScaleX(1.0f);
                ne5Var4.setScaleY(1.0f);
                ne5Var4.setAlpha(1.0f);
                if (this.b) {
                    ne5Var3.y.removeView(ne5Var4);
                    ne5Var3.e();
                }
                ne5Var4.setVisibility(8);
                return;
            case 6:
                hua huaVar = (hua) obj;
                dm6 dm6Var = (dm6) obj2;
                if (!dm6Var.K && this.b) {
                    dm6Var.K1(true, true);
                }
                huaVar.setVisibility(8);
                huaVar.g();
                huaVar.setX(0.0f);
                return;
            case 7:
                xo8 xo8Var = (xo8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                xo8Var.E = f2;
                xo8Var.c.invalidate();
                xo8Var.d.invalidate();
                xo8Var.e();
                oo8 oo8Var = (oo8) obj;
                if (oo8Var != null) {
                    oo8Var.run();
                    return;
                }
                return;
            case 8:
                d69 d69Var = (d69) obj2;
                if (d69Var.U == animator) {
                    d69Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                l69 l69Var = (l69) obj2;
                l69Var.m0();
                z69 z69Var = l69Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                z69Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((vx9) obj2).P.k0 = null;
                if (!this.b && (dx9Var = (dx9) obj) != null) {
                    dx9Var.run();
                    return;
                }
                return;
            case 11:
                d1a d1aVar = (d1a) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                d1aVar.r = f3;
                d1aVar.E.setScaleX(pl.T1(0.8f, 1.0f, f3));
                d1aVar.E.setScaleY(pl.T1(0.8f, 1.0f, d1aVar.r));
                d1aVar.E.setAlpha(d1aVar.r);
                d1aVar.s.invalidate();
                d1aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    pl.e3(runnable);
                    return;
                }
                return;
            case 12:
                d5a d5aVar = (d5a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                d5aVar.s = f2;
                d5aVar.b.invalidate();
                d5aVar.c.invalidate();
                d5aVar.e();
                TextView textView = d5aVar.E;
                if (textView != null) {
                    textView.setAlpha(d5aVar.s);
                }
                if (d5aVar.T) {
                    d5aVar.O.invalidate();
                }
                if (!d5aVar.T && (c5aVar = d5aVar.O) != null && c5aVar.getSeekBarWaveform() != null) {
                    q5a seekBarWaveform = d5aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = d5aVar.s;
                    ld2 ld2Var2 = seekBarWaveform.n;
                    if (ld2Var2 != null) {
                        ld2Var2.invalidate();
                    }
                }
                y4a y4aVar = (y4a) obj;
                if (y4aVar != null) {
                    y4aVar.run();
                    return;
                }
                return;
            case 13:
                ufb ufbVar = (ufb) obj2;
                u1 u1Var = ufbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                ufbVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(pl.T1(0.9f, 1.0f, ufbVar.E));
                u1Var.setScaleY(pl.T1(0.9f, 1.0f, ufbVar.E));
                ufbVar.b.invalidate();
                ofb ofbVar = (ofb) obj;
                if (ofbVar != null) {
                    pl.e3(ofbVar);
                    return;
                }
                return;
            case 14:
                ((bjb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                y0c y0cVar = (y0c) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                y0cVar.y = f2;
                y0cVar.b.invalidate();
                y0cVar.c.invalidate();
                y0cVar.e();
                z98 z98Var = (z98) obj;
                if (z98Var != null) {
                    z98Var.run();
                    return;
                }
                return;
        }
    }

    public dx(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public dx(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
