package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class mx extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;
    public final Object d;

    public mx(Object obj, Object obj2, boolean z, byte b) {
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
        by9 by9Var;
        y5a y5aVar;
        byte b = this.a;
        int i = 8;
        float f2 = 1.0f;
        float f3 = 0.0f;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ox oxVar = (ox) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                oxVar.y = f2;
                if (!oxVar.n) {
                    oxVar.A();
                }
                oxVar.s();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                oxVar.r();
                return;
            case 1:
                hw1 hw1Var = (hw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = hw1Var.T8;
                    if (bitmap != null) {
                        hw1Var.U8 = null;
                        hw1Var.V8 = null;
                        bitmap.recycle();
                        hw1Var.T8 = null;
                    }
                    td2 td2Var = (td2) obj;
                    if (td2Var != null) {
                        td2Var.invalidate();
                    }
                    hw1Var.Pb(null);
                    hw1Var.e9 = null;
                    hw1Var.m1.invalidate();
                    hw1Var.A0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                btb btbVar = ((cb2) obj2).O;
                if (this.b) {
                    i = 0;
                }
                btbVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                l73 l73Var = (l73) obj2;
                l73Var.F.remove((ValueAnimator) obj);
                l73Var.a(this.b);
                return;
            case 4:
                xe5 xe5Var = (xe5) obj2;
                xc5 xc5Var = xe5Var.o4;
                yf5 yf5Var = (yf5) obj;
                if (yf5Var != null) {
                    yf5Var.f = false;
                }
                ru7.f(xe5Var.j1.a).j(xe5Var.O4);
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
                hva hvaVar = (hva) obj;
                nn6 nn6Var = (nn6) obj2;
                if (!nn6Var.K && this.b) {
                    nn6Var.M1(true, true);
                }
                hvaVar.setVisibility(8);
                hvaVar.g();
                hvaVar.setX(0.0f);
                return;
            case 7:
                aq8 aq8Var = (aq8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                aq8Var.E = f2;
                aq8Var.c.invalidate();
                aq8Var.d.invalidate();
                aq8Var.e();
                sp8 sp8Var = (sp8) obj;
                if (sp8Var != null) {
                    sp8Var.run();
                    return;
                }
                return;
            case 8:
                i79 i79Var = (i79) obj2;
                if (i79Var.U == animator) {
                    i79Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                r79 r79Var = (r79) obj2;
                r79Var.n0();
                f89 f89Var = r79Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                f89Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((ty9) obj2).P.k0 = null;
                if (!this.b && (by9Var = (by9) obj) != null) {
                    by9Var.run();
                    return;
                }
                return;
            case 11:
                a2a a2aVar = (a2a) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                a2aVar.r = f3;
                a2aVar.E.setScaleX(am.U1(0.8f, 1.0f, f3));
                a2aVar.E.setScaleY(am.U1(0.8f, 1.0f, a2aVar.r));
                a2aVar.E.setAlpha(a2aVar.r);
                a2aVar.s.invalidate();
                a2aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    am.f3(runnable);
                    return;
                }
                return;
            case 12:
                z5a z5aVar = (z5a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                z5aVar.s = f2;
                z5aVar.b.invalidate();
                z5aVar.c.invalidate();
                z5aVar.e();
                TextView textView = z5aVar.E;
                if (textView != null) {
                    textView.setAlpha(z5aVar.s);
                }
                if (z5aVar.T) {
                    z5aVar.O.invalidate();
                }
                if (!z5aVar.T && (y5aVar = z5aVar.O) != null && y5aVar.getSeekBarWaveform() != null) {
                    o6a seekBarWaveform = z5aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = z5aVar.s;
                    td2 td2Var2 = seekBarWaveform.n;
                    if (td2Var2 != null) {
                        td2Var2.invalidate();
                    }
                }
                u5a u5aVar = (u5a) obj;
                if (u5aVar != null) {
                    u5aVar.run();
                    return;
                }
                return;
            case 13:
                tgb tgbVar = (tgb) obj2;
                u1 u1Var = tgbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                tgbVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(am.U1(0.9f, 1.0f, tgbVar.E));
                u1Var.setScaleY(am.U1(0.9f, 1.0f, tgbVar.E));
                tgbVar.b.invalidate();
                ngb ngbVar = (ngb) obj;
                if (ngbVar != null) {
                    am.f3(ngbVar);
                    return;
                }
                return;
            case 14:
                ((bkb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                t1c t1cVar = (t1c) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                t1cVar.y = f2;
                t1cVar.b.invalidate();
                t1cVar.c.invalidate();
                t1cVar.e();
                cb8 cb8Var = (cb8) obj;
                if (cb8Var != null) {
                    cb8Var.run();
                    return;
                }
                return;
        }
    }

    public mx(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public mx(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
