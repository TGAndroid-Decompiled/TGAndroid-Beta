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
        kz9 kz9Var;
        g7a g7aVar;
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
                gw1 gw1Var = (gw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = gw1Var.T8;
                    if (bitmap != null) {
                        gw1Var.U8 = null;
                        gw1Var.V8 = null;
                        bitmap.recycle();
                        gw1Var.T8 = null;
                    }
                    yd2 yd2Var = (yd2) obj;
                    if (yd2Var != null) {
                        yd2Var.invalidate();
                    }
                    gw1Var.Lb(null);
                    gw1Var.e9 = null;
                    gw1Var.m1.invalidate();
                    gw1Var.A0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                yub yubVar = ((fb2) obj2).O;
                if (this.b) {
                    i = 0;
                }
                yubVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                z73 z73Var = (z73) obj2;
                z73Var.F.remove((ValueAnimator) obj);
                z73Var.a(this.b);
                return;
            case 4:
                vf5 vf5Var = (vf5) obj2;
                vd5 vd5Var = vf5Var.o4;
                wg5 wg5Var = (wg5) obj;
                if (wg5Var != null) {
                    wg5Var.f = false;
                }
                sv7.f(vf5Var.j1.a).j(vf5Var.O4);
                vf5Var.N4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                vf5Var.S3 = f;
                vf5Var.P3.n = f;
                if (!z) {
                    vf5Var.H4.setAlpha(0);
                    vf5Var.M0();
                    if (vf5Var.T3.getParent() != null) {
                        vf5Var.b.removeView(vf5Var.T3);
                    }
                    vf5Var.T3 = null;
                    vd5Var.setVisibility(8);
                    vf5Var.U3 = false;
                    vf5Var.N1.X = true;
                    vf5Var.Q3.setVisibility(8);
                    if (vf5Var.h2) {
                        vf5Var.h2 = false;
                        vf5Var.y0(true);
                    }
                    wg5 wg5Var2 = vf5Var.K4;
                    if (wg5Var2 != null) {
                        wg5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    vd5Var.setAlpha(1.0f);
                    vd5Var.setScaleX(1.0f);
                    vd5Var.setScaleY(1.0f);
                    vd5Var.setTranslationX(0.0f);
                    vd5Var.setTranslationY(0.0f);
                }
                vf5Var.D0();
                vf5Var.b.invalidate();
                vf5Var.h1.invalidate();
                vf5Var.F1.invalidate();
                return;
            case 5:
                wg5 wg5Var3 = (wg5) obj2;
                wg5 wg5Var4 = (wg5) obj;
                wg5Var4.setScaleX(1.0f);
                wg5Var4.setScaleY(1.0f);
                wg5Var4.setAlpha(1.0f);
                if (this.b) {
                    wg5Var3.y.removeView(wg5Var4);
                    wg5Var3.e();
                }
                wg5Var4.setVisibility(8);
                return;
            case 6:
                twa twaVar = (twa) obj;
                lo6 lo6Var = (lo6) obj2;
                if (!lo6Var.K && this.b) {
                    lo6Var.M1(true, true);
                }
                twaVar.setVisibility(8);
                twaVar.g();
                twaVar.setX(0.0f);
                return;
            case 7:
                er8 er8Var = (er8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                er8Var.E = f2;
                er8Var.c.invalidate();
                er8Var.d.invalidate();
                er8Var.e();
                wq8 wq8Var = (wq8) obj;
                if (wq8Var != null) {
                    wq8Var.run();
                    return;
                }
                return;
            case 8:
                n89 n89Var = (n89) obj2;
                if (n89Var.U == animator) {
                    n89Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                w89 w89Var = (w89) obj2;
                w89Var.n0();
                k99 k99Var = w89Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                k99Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((c0a) obj2).P.k0 = null;
                if (!this.b && (kz9Var = (kz9) obj) != null) {
                    kz9Var.run();
                    return;
                }
                return;
            case 11:
                k3a k3aVar = (k3a) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                k3aVar.r = f3;
                k3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, f3));
                k3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, k3aVar.r));
                k3aVar.E.setAlpha(k3aVar.r);
                k3aVar.s.invalidate();
                k3aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    bm.f3(runnable);
                    return;
                }
                return;
            case 12:
                h7a h7aVar = (h7a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                h7aVar.s = f2;
                h7aVar.b.invalidate();
                h7aVar.c.invalidate();
                h7aVar.e();
                TextView textView = h7aVar.E;
                if (textView != null) {
                    textView.setAlpha(h7aVar.s);
                }
                if (h7aVar.T) {
                    h7aVar.O.invalidate();
                }
                if (!h7aVar.T && (g7aVar = h7aVar.O) != null && g7aVar.getSeekBarWaveform() != null) {
                    w7a seekBarWaveform = h7aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = h7aVar.s;
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                    }
                }
                c7a c7aVar = (c7a) obj;
                if (c7aVar != null) {
                    c7aVar.run();
                    return;
                }
                return;
            case 13:
                pib pibVar = (pib) obj2;
                u1 u1Var = pibVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                pibVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, pibVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, pibVar.E));
                pibVar.b.invalidate();
                jib jibVar = (jib) obj;
                if (jibVar != null) {
                    bm.f3(jibVar);
                    return;
                }
                return;
            case 14:
                ((xlb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                u3c u3cVar = (u3c) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                u3cVar.y = f2;
                u3cVar.b.invalidate();
                u3cVar.c.invalidate();
                u3cVar.e();
                ic8 ic8Var = (ic8) obj;
                if (ic8Var != null) {
                    ic8Var.run();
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
