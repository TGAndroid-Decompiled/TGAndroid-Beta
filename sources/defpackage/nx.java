package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class nx extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;
    public final Object d;

    public nx(Object obj, Object obj2, boolean z, byte b) {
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
        f1a f1aVar;
        d9a d9aVar;
        byte b = this.a;
        int i = 8;
        float f2 = 1.0f;
        float f3 = 0.0f;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                px pxVar = (px) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                pxVar.y = f2;
                if (!pxVar.n) {
                    pxVar.A();
                }
                pxVar.u();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                pxVar.r();
                return;
            case 1:
                zv1 zv1Var = (zv1) obj2;
                if (!this.b) {
                    Bitmap bitmap = zv1Var.V8;
                    if (bitmap != null) {
                        zv1Var.W8 = null;
                        zv1Var.X8 = null;
                        bitmap.recycle();
                        zv1Var.V8 = null;
                    }
                    yd2 yd2Var = (yd2) obj;
                    if (yd2Var != null) {
                        yd2Var.invalidate();
                    }
                    zv1Var.Ob(null);
                    zv1Var.g9 = null;
                    zv1Var.n1.invalidate();
                    zv1Var.B0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                gxb gxbVar = ((eb2) obj2).P;
                if (this.b) {
                    i = 0;
                }
                gxbVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                u73 u73Var = (u73) obj2;
                u73Var.F.remove((ValueAnimator) obj);
                u73Var.a(this.b);
                return;
            case 4:
                jg5 jg5Var = (jg5) obj2;
                he5 he5Var = jg5Var.o4;
                jh5 jh5Var = (jh5) obj;
                if (jh5Var != null) {
                    jh5Var.f = false;
                }
                xw7.f(jg5Var.j1.a).j(jg5Var.O4);
                jg5Var.N4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                jg5Var.S3 = f;
                jg5Var.P3.n = f;
                if (!z) {
                    jg5Var.H4.setAlpha(0);
                    jg5Var.N0();
                    if (jg5Var.T3.getParent() != null) {
                        jg5Var.b.removeView(jg5Var.T3);
                    }
                    jg5Var.T3 = null;
                    he5Var.setVisibility(8);
                    jg5Var.U3 = false;
                    jg5Var.N1.X = true;
                    jg5Var.Q3.setVisibility(8);
                    if (jg5Var.h2) {
                        jg5Var.h2 = false;
                        jg5Var.z0(true);
                    }
                    jh5 jh5Var2 = jg5Var.K4;
                    if (jh5Var2 != null) {
                        jh5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    he5Var.setAlpha(1.0f);
                    he5Var.setScaleX(1.0f);
                    he5Var.setScaleY(1.0f);
                    he5Var.setTranslationX(0.0f);
                    he5Var.setTranslationY(0.0f);
                }
                jg5Var.E0();
                jg5Var.b.invalidate();
                jg5Var.h1.invalidate();
                jg5Var.F1.invalidate();
                return;
            case 5:
                jh5 jh5Var3 = (jh5) obj2;
                jh5 jh5Var4 = (jh5) obj;
                jh5Var4.setScaleX(1.0f);
                jh5Var4.setScaleY(1.0f);
                jh5Var4.setAlpha(1.0f);
                if (this.b) {
                    jh5Var3.y.removeView(jh5Var4);
                    jh5Var3.e();
                }
                jh5Var4.setVisibility(8);
                return;
            case 6:
                uya uyaVar = (uya) obj;
                cp6 cp6Var = (cp6) obj2;
                if (!cp6Var.K && this.b) {
                    cp6Var.U1(true, true);
                }
                uyaVar.setVisibility(8);
                uyaVar.g();
                uyaVar.setX(0.0f);
                return;
            case 7:
                ws8 ws8Var = (ws8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                ws8Var.E = f2;
                ws8Var.c.invalidate();
                ws8Var.d.invalidate();
                ws8Var.e();
                os8 os8Var = (os8) obj;
                if (os8Var != null) {
                    os8Var.run();
                    return;
                }
                return;
            case 8:
                ka9 ka9Var = (ka9) obj2;
                if (ka9Var.U == animator) {
                    ka9Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                sa9 sa9Var = (sa9) obj2;
                sa9Var.m0();
                hb9 hb9Var = sa9Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                hb9Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((x1a) obj2).P.k0 = null;
                if (!this.b && (f1aVar = (f1a) obj) != null) {
                    f1aVar.run();
                    return;
                }
                return;
            case 11:
                g5a g5aVar = (g5a) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                g5aVar.r = f3;
                g5aVar.E.setScaleX(bm.V1(0.8f, 1.0f, f3));
                g5aVar.E.setScaleY(bm.V1(0.8f, 1.0f, g5aVar.r));
                g5aVar.E.setAlpha(g5aVar.r);
                g5aVar.s.invalidate();
                g5aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    bm.g3(runnable);
                    return;
                }
                return;
            case 12:
                e9a e9aVar = (e9a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                e9aVar.s = f2;
                e9aVar.b.invalidate();
                e9aVar.c.invalidate();
                e9aVar.e();
                TextView textView = e9aVar.E;
                if (textView != null) {
                    textView.setAlpha(e9aVar.s);
                }
                if (e9aVar.T) {
                    e9aVar.O.invalidate();
                }
                if (!e9aVar.T && (d9aVar = e9aVar.O) != null && d9aVar.getSeekBarWaveform() != null) {
                    t9a seekBarWaveform = e9aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = e9aVar.s;
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                    }
                }
                z8a z8aVar = (z8a) obj;
                if (z8aVar != null) {
                    z8aVar.run();
                    return;
                }
                return;
            case 13:
                pkb pkbVar = (pkb) obj2;
                u1 u1Var = pkbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                pkbVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(bm.V1(0.9f, 1.0f, pkbVar.E));
                u1Var.setScaleY(bm.V1(0.9f, 1.0f, pkbVar.E));
                pkbVar.b.invalidate();
                kkb kkbVar = (kkb) obj;
                if (kkbVar != null) {
                    bm.g3(kkbVar);
                    return;
                }
                return;
            case 14:
                ((xnb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                m6c m6cVar = (m6c) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                m6cVar.y = f2;
                m6cVar.b.invalidate();
                m6cVar.c.invalidate();
                m6cVar.e();
                n68 n68Var = (n68) obj;
                if (n68Var != null) {
                    n68Var.run();
                    return;
                }
                return;
        }
    }

    public nx(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public nx(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
