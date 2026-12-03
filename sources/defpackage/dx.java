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
        vv9 vv9Var;
        u3a u3aVar;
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
                cw1 cw1Var = (cw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = cw1Var.T8;
                    if (bitmap != null) {
                        cw1Var.U8 = null;
                        cw1Var.V8 = null;
                        bitmap.recycle();
                        cw1Var.T8 = null;
                    }
                    md2 md2Var = (md2) obj;
                    if (md2Var != null) {
                        md2Var.invalidate();
                    }
                    cw1Var.Nb(null);
                    cw1Var.e9 = null;
                    cw1Var.m1.invalidate();
                    cw1Var.A0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                qqb qqbVar = ((va2) obj2).O;
                if (this.b) {
                    i = 0;
                }
                qqbVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                e73 e73Var = (e73) obj2;
                e73Var.F.remove((ValueAnimator) obj);
                e73Var.a(this.b);
                return;
            case 4:
                fd5 fd5Var = (fd5) obj2;
                eb5 eb5Var = fd5Var.o4;
                ge5 ge5Var = (ge5) obj;
                if (ge5Var != null) {
                    ge5Var.f = false;
                }
                es7.f(fd5Var.j1.a).j(fd5Var.O4);
                fd5Var.N4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                fd5Var.S3 = f;
                fd5Var.P3.n = f;
                if (!z) {
                    fd5Var.H4.setAlpha(0);
                    fd5Var.M0();
                    if (fd5Var.T3.getParent() != null) {
                        fd5Var.b.removeView(fd5Var.T3);
                    }
                    fd5Var.T3 = null;
                    eb5Var.setVisibility(8);
                    fd5Var.U3 = false;
                    fd5Var.N1.X = true;
                    fd5Var.Q3.setVisibility(8);
                    if (fd5Var.h2) {
                        fd5Var.h2 = false;
                        fd5Var.y0(true);
                    }
                    ge5 ge5Var2 = fd5Var.K4;
                    if (ge5Var2 != null) {
                        ge5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    eb5Var.setAlpha(1.0f);
                    eb5Var.setScaleX(1.0f);
                    eb5Var.setScaleY(1.0f);
                    eb5Var.setTranslationX(0.0f);
                    eb5Var.setTranslationY(0.0f);
                }
                fd5Var.D0();
                fd5Var.b.invalidate();
                fd5Var.h1.invalidate();
                fd5Var.F1.invalidate();
                return;
            case 5:
                ge5 ge5Var3 = (ge5) obj2;
                ge5 ge5Var4 = (ge5) obj;
                ge5Var4.setScaleX(1.0f);
                ge5Var4.setScaleY(1.0f);
                ge5Var4.setAlpha(1.0f);
                if (this.b) {
                    ge5Var3.y.removeView(ge5Var4);
                    ge5Var3.e();
                }
                ge5Var4.setVisibility(8);
                return;
            case 6:
                vsa vsaVar = (vsa) obj;
                tl6 tl6Var = (tl6) obj2;
                if (!tl6Var.K && this.b) {
                    tl6Var.K1(true, true);
                }
                vsaVar.setVisibility(8);
                vsaVar.g();
                vsaVar.setX(0.0f);
                return;
            case 7:
                pn8 pn8Var = (pn8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                pn8Var.E = f2;
                pn8Var.c.invalidate();
                pn8Var.d.invalidate();
                pn8Var.e();
                hn8 hn8Var = (hn8) obj;
                if (hn8Var != null) {
                    hn8Var.run();
                    return;
                }
                return;
            case 8:
                u49 u49Var = (u49) obj2;
                if (u49Var.U == animator) {
                    u49Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                c59 c59Var = (c59) obj2;
                c59Var.m0();
                q59 q59Var = c59Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                q59Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((nw9) obj2).P.k0 = null;
                if (!this.b && (vv9Var = (vv9) obj) != null) {
                    vv9Var.run();
                    return;
                }
                return;
            case 11:
                wz9 wz9Var = (wz9) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                wz9Var.r = f3;
                wz9Var.E.setScaleX(pl.T1(0.8f, 1.0f, f3));
                wz9Var.E.setScaleY(pl.T1(0.8f, 1.0f, wz9Var.r));
                wz9Var.E.setAlpha(wz9Var.r);
                wz9Var.s.invalidate();
                wz9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    pl.e3(runnable);
                    return;
                }
                return;
            case 12:
                v3a v3aVar = (v3a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                v3aVar.s = f2;
                v3aVar.b.invalidate();
                v3aVar.c.invalidate();
                v3aVar.e();
                TextView textView = v3aVar.E;
                if (textView != null) {
                    textView.setAlpha(v3aVar.s);
                }
                if (v3aVar.T) {
                    v3aVar.O.invalidate();
                }
                if (!v3aVar.T && (u3aVar = v3aVar.O) != null && u3aVar.getSeekBarWaveform() != null) {
                    i4a seekBarWaveform = v3aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = v3aVar.s;
                    md2 md2Var2 = seekBarWaveform.n;
                    if (md2Var2 != null) {
                        md2Var2.invalidate();
                    }
                }
                q3a q3aVar = (q3a) obj;
                if (q3aVar != null) {
                    q3aVar.run();
                    return;
                }
                return;
            case 13:
                feb febVar = (feb) obj2;
                u1 u1Var = febVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                febVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(pl.T1(0.9f, 1.0f, febVar.E));
                u1Var.setScaleY(pl.T1(0.9f, 1.0f, febVar.E));
                febVar.b.invalidate();
                zdb zdbVar = (zdb) obj;
                if (zdbVar != null) {
                    pl.e3(zdbVar);
                    return;
                }
                return;
            case 14:
                ((ohb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                izb izbVar = (izb) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                izbVar.y = f2;
                izbVar.b.invalidate();
                izbVar.c.invalidate();
                izbVar.e();
                r88 r88Var = (r88) obj;
                if (r88Var != null) {
                    r88Var.run();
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
