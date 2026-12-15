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
        jz9 jz9Var;
        f7a f7aVar;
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
                wub wubVar = ((fb2) obj2).O;
                if (this.b) {
                    i = 0;
                }
                wubVar.setVisibility(i);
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
                uf5 uf5Var = (uf5) obj2;
                ud5 ud5Var = uf5Var.o4;
                vg5 vg5Var = (vg5) obj;
                if (vg5Var != null) {
                    vg5Var.f = false;
                }
                rv7.f(uf5Var.j1.a).j(uf5Var.O4);
                uf5Var.N4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                uf5Var.S3 = f;
                uf5Var.P3.n = f;
                if (!z) {
                    uf5Var.H4.setAlpha(0);
                    uf5Var.M0();
                    if (uf5Var.T3.getParent() != null) {
                        uf5Var.b.removeView(uf5Var.T3);
                    }
                    uf5Var.T3 = null;
                    ud5Var.setVisibility(8);
                    uf5Var.U3 = false;
                    uf5Var.N1.X = true;
                    uf5Var.Q3.setVisibility(8);
                    if (uf5Var.h2) {
                        uf5Var.h2 = false;
                        uf5Var.y0(true);
                    }
                    vg5 vg5Var2 = uf5Var.K4;
                    if (vg5Var2 != null) {
                        vg5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    ud5Var.setAlpha(1.0f);
                    ud5Var.setScaleX(1.0f);
                    ud5Var.setScaleY(1.0f);
                    ud5Var.setTranslationX(0.0f);
                    ud5Var.setTranslationY(0.0f);
                }
                uf5Var.D0();
                uf5Var.b.invalidate();
                uf5Var.h1.invalidate();
                uf5Var.F1.invalidate();
                return;
            case 5:
                vg5 vg5Var3 = (vg5) obj2;
                vg5 vg5Var4 = (vg5) obj;
                vg5Var4.setScaleX(1.0f);
                vg5Var4.setScaleY(1.0f);
                vg5Var4.setAlpha(1.0f);
                if (this.b) {
                    vg5Var3.y.removeView(vg5Var4);
                    vg5Var3.e();
                }
                vg5Var4.setVisibility(8);
                return;
            case 6:
                swa swaVar = (swa) obj;
                ko6 ko6Var = (ko6) obj2;
                if (!ko6Var.K && this.b) {
                    ko6Var.M1(true, true);
                }
                swaVar.setVisibility(8);
                swaVar.g();
                swaVar.setX(0.0f);
                return;
            case 7:
                dr8 dr8Var = (dr8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                dr8Var.E = f2;
                dr8Var.c.invalidate();
                dr8Var.d.invalidate();
                dr8Var.e();
                vq8 vq8Var = (vq8) obj;
                if (vq8Var != null) {
                    vq8Var.run();
                    return;
                }
                return;
            case 8:
                m89 m89Var = (m89) obj2;
                if (m89Var.U == animator) {
                    m89Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                v89 v89Var = (v89) obj2;
                v89Var.n0();
                j99 j99Var = v89Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                j99Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((b0a) obj2).P.k0 = null;
                if (!this.b && (jz9Var = (jz9) obj) != null) {
                    jz9Var.run();
                    return;
                }
                return;
            case 11:
                j3a j3aVar = (j3a) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                j3aVar.r = f3;
                j3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, f3));
                j3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, j3aVar.r));
                j3aVar.E.setAlpha(j3aVar.r);
                j3aVar.s.invalidate();
                j3aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    bm.f3(runnable);
                    return;
                }
                return;
            case 12:
                g7a g7aVar = (g7a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                g7aVar.s = f2;
                g7aVar.b.invalidate();
                g7aVar.c.invalidate();
                g7aVar.e();
                TextView textView = g7aVar.E;
                if (textView != null) {
                    textView.setAlpha(g7aVar.s);
                }
                if (g7aVar.T) {
                    g7aVar.O.invalidate();
                }
                if (!g7aVar.T && (f7aVar = g7aVar.O) != null && f7aVar.getSeekBarWaveform() != null) {
                    v7a seekBarWaveform = g7aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = g7aVar.s;
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                    }
                }
                b7a b7aVar = (b7a) obj;
                if (b7aVar != null) {
                    b7aVar.run();
                    return;
                }
                return;
            case 13:
                mib mibVar = (mib) obj2;
                u1 u1Var = mibVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                mibVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, mibVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, mibVar.E));
                mibVar.b.invalidate();
                gib gibVar = (gib) obj;
                if (gibVar != null) {
                    bm.f3(gibVar);
                    return;
                }
                return;
            case 14:
                ((ulb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                s3c s3cVar = (s3c) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                s3cVar.y = f2;
                s3cVar.b.invalidate();
                s3cVar.c.invalidate();
                s3cVar.e();
                hc8 hc8Var = (hc8) obj;
                if (hc8Var != null) {
                    hc8Var.run();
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
