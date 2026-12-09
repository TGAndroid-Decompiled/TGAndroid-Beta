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
        ky9 ky9Var;
        g6a g6aVar;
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
                pxVar.t();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                pxVar.r();
                return;
            case 1:
                kw1 kw1Var = (kw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = kw1Var.T8;
                    if (bitmap != null) {
                        kw1Var.U8 = null;
                        kw1Var.V8 = null;
                        bitmap.recycle();
                        kw1Var.T8 = null;
                    }
                    vd2 vd2Var = (vd2) obj;
                    if (vd2Var != null) {
                        vd2Var.invalidate();
                    }
                    kw1Var.Ob(null);
                    kw1Var.e9 = null;
                    kw1Var.m1.invalidate();
                    kw1Var.A0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                gtb gtbVar = ((eb2) obj2).O;
                if (this.b) {
                    i = 0;
                }
                gtbVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                n73 n73Var = (n73) obj2;
                n73Var.F.remove((ValueAnimator) obj);
                n73Var.a(this.b);
                return;
            case 4:
                xe5 xe5Var = (xe5) obj2;
                xc5 xc5Var = xe5Var.o4;
                yf5 yf5Var = (yf5) obj;
                if (yf5Var != null) {
                    yf5Var.f = false;
                }
                dv7.f(xe5Var.j1.a).j(xe5Var.O4);
                xe5Var.N4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xe5Var.S3 = f;
                xe5Var.P3.n = f;
                if (!z) {
                    xe5Var.H4.setAlpha(0);
                    xe5Var.M0();
                    if (xe5Var.T3.getParent() != null) {
                        xe5Var.b.removeView(xe5Var.T3);
                    }
                    xe5Var.T3 = null;
                    xc5Var.setVisibility(8);
                    xe5Var.U3 = false;
                    xe5Var.N1.X = true;
                    xe5Var.Q3.setVisibility(8);
                    if (xe5Var.h2) {
                        xe5Var.h2 = false;
                        xe5Var.y0(true);
                    }
                    yf5 yf5Var2 = xe5Var.K4;
                    if (yf5Var2 != null) {
                        yf5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    xc5Var.setAlpha(1.0f);
                    xc5Var.setScaleX(1.0f);
                    xc5Var.setScaleY(1.0f);
                    xc5Var.setTranslationX(0.0f);
                    xc5Var.setTranslationY(0.0f);
                }
                xe5Var.D0();
                xe5Var.b.invalidate();
                xe5Var.h1.invalidate();
                xe5Var.F1.invalidate();
                return;
            case 5:
                yf5 yf5Var3 = (yf5) obj2;
                yf5 yf5Var4 = (yf5) obj;
                yf5Var4.setScaleX(1.0f);
                yf5Var4.setScaleY(1.0f);
                yf5Var4.setAlpha(1.0f);
                if (this.b) {
                    yf5Var3.y.removeView(yf5Var4);
                    yf5Var3.e();
                }
                yf5Var4.setVisibility(8);
                return;
            case 6:
                nva nvaVar = (nva) obj;
                nn6 nn6Var = (nn6) obj2;
                if (!nn6Var.K && this.b) {
                    nn6Var.L1(true, true);
                }
                nvaVar.setVisibility(8);
                nvaVar.g();
                nvaVar.setX(0.0f);
                return;
            case 7:
                kq8 kq8Var = (kq8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                kq8Var.E = f2;
                kq8Var.c.invalidate();
                kq8Var.d.invalidate();
                kq8Var.e();
                cq8 cq8Var = (cq8) obj;
                if (cq8Var != null) {
                    cq8Var.run();
                    return;
                }
                return;
            case 8:
                s79 s79Var = (s79) obj2;
                if (s79Var.U == animator) {
                    s79Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                a89 a89Var = (a89) obj2;
                a89Var.m0();
                o89 o89Var = a89Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                o89Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((cz9) obj2).P.k0 = null;
                if (!this.b && (ky9Var = (ky9) obj) != null) {
                    ky9Var.run();
                    return;
                }
                return;
            case 11:
                j2a j2aVar = (j2a) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                j2aVar.r = f3;
                j2aVar.E.setScaleX(bm.U1(0.8f, 1.0f, f3));
                j2aVar.E.setScaleY(bm.U1(0.8f, 1.0f, j2aVar.r));
                j2aVar.E.setAlpha(j2aVar.r);
                j2aVar.s.invalidate();
                j2aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    bm.f3(runnable);
                    return;
                }
                return;
            case 12:
                h6a h6aVar = (h6a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                h6aVar.s = f2;
                h6aVar.b.invalidate();
                h6aVar.c.invalidate();
                h6aVar.e();
                TextView textView = h6aVar.E;
                if (textView != null) {
                    textView.setAlpha(h6aVar.s);
                }
                if (h6aVar.T) {
                    h6aVar.O.invalidate();
                }
                if (!h6aVar.T && (g6aVar = h6aVar.O) != null && g6aVar.getSeekBarWaveform() != null) {
                    u6a seekBarWaveform = h6aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = h6aVar.s;
                    vd2 vd2Var2 = seekBarWaveform.n;
                    if (vd2Var2 != null) {
                        vd2Var2.invalidate();
                    }
                }
                c6a c6aVar = (c6a) obj;
                if (c6aVar != null) {
                    c6aVar.run();
                    return;
                }
                return;
            case 13:
                xgb xgbVar = (xgb) obj2;
                u1 u1Var = xgbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                xgbVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, xgbVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, xgbVar.E));
                xgbVar.b.invalidate();
                sgb sgbVar = (sgb) obj;
                if (sgbVar != null) {
                    bm.f3(sgbVar);
                    return;
                }
                return;
            case 14:
                ((gkb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                z1c z1cVar = (z1c) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                z1cVar.y = f2;
                z1cVar.b.invalidate();
                z1cVar.c.invalidate();
                z1cVar.e();
                lb8 lb8Var = (lb8) obj;
                if (lb8Var != null) {
                    lb8Var.run();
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
