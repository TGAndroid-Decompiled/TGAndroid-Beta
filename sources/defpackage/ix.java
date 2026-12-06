package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class ix extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;
    public final Object d;

    public ix(Object obj, Object obj2, boolean z, byte b) {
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
        ox9 ox9Var;
        m5a m5aVar;
        byte b = this.a;
        int i = 8;
        float f2 = 1.0f;
        float f3 = 0.0f;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                kx kxVar = (kx) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                kxVar.y = f2;
                if (!kxVar.n) {
                    kxVar.A();
                }
                kxVar.s();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                kxVar.r();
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
                    qd2 qd2Var = (qd2) obj;
                    if (qd2Var != null) {
                        qd2Var.invalidate();
                    }
                    gw1Var.Ob(null);
                    gw1Var.e9 = null;
                    gw1Var.m1.invalidate();
                    gw1Var.A0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ksb ksbVar = ((za2) obj2).O;
                if (this.b) {
                    i = 0;
                }
                ksbVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                h73 h73Var = (h73) obj2;
                h73Var.F.remove((ValueAnimator) obj);
                h73Var.a(this.b);
                return;
            case 4:
                td5 td5Var = (td5) obj2;
                sb5 sb5Var = td5Var.o4;
                te5 te5Var = (te5) obj;
                if (te5Var != null) {
                    te5Var.f = false;
                }
                yt7.f(td5Var.j1.a).j(td5Var.O4);
                td5Var.N4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                td5Var.S3 = f;
                td5Var.P3.n = f;
                if (!z) {
                    td5Var.H4.setAlpha(0);
                    td5Var.M0();
                    if (td5Var.T3.getParent() != null) {
                        td5Var.b.removeView(td5Var.T3);
                    }
                    td5Var.T3 = null;
                    sb5Var.setVisibility(8);
                    td5Var.U3 = false;
                    td5Var.N1.X = true;
                    td5Var.Q3.setVisibility(8);
                    if (td5Var.h2) {
                        td5Var.h2 = false;
                        td5Var.y0(true);
                    }
                    te5 te5Var2 = td5Var.K4;
                    if (te5Var2 != null) {
                        te5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    sb5Var.setAlpha(1.0f);
                    sb5Var.setScaleX(1.0f);
                    sb5Var.setScaleY(1.0f);
                    sb5Var.setTranslationX(0.0f);
                    sb5Var.setTranslationY(0.0f);
                }
                td5Var.D0();
                td5Var.b.invalidate();
                td5Var.h1.invalidate();
                td5Var.F1.invalidate();
                return;
            case 5:
                te5 te5Var3 = (te5) obj2;
                te5 te5Var4 = (te5) obj;
                te5Var4.setScaleX(1.0f);
                te5Var4.setScaleY(1.0f);
                te5Var4.setAlpha(1.0f);
                if (this.b) {
                    te5Var3.y.removeView(te5Var4);
                    te5Var3.e();
                }
                te5Var4.setVisibility(8);
                return;
            case 6:
                qua quaVar = (qua) obj;
                im6 im6Var = (im6) obj2;
                if (!im6Var.K && this.b) {
                    im6Var.K1(true, true);
                }
                quaVar.setVisibility(8);
                quaVar.g();
                quaVar.setX(0.0f);
                return;
            case 7:
                fp8 fp8Var = (fp8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                fp8Var.E = f2;
                fp8Var.c.invalidate();
                fp8Var.d.invalidate();
                fp8Var.e();
                vo8 vo8Var = (vo8) obj;
                if (vo8Var != null) {
                    vo8Var.run();
                    return;
                }
                return;
            case 8:
                m69 m69Var = (m69) obj2;
                if (m69Var.U == animator) {
                    m69Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                u69 u69Var = (u69) obj2;
                u69Var.m0();
                i79 i79Var = u69Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                i79Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((gy9) obj2).P.k0 = null;
                if (!this.b && (ox9Var = (ox9) obj) != null) {
                    ox9Var.run();
                    return;
                }
                return;
            case 11:
                o1a o1aVar = (o1a) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                o1aVar.r = f3;
                o1aVar.E.setScaleX(ul.T1(0.8f, 1.0f, f3));
                o1aVar.E.setScaleY(ul.T1(0.8f, 1.0f, o1aVar.r));
                o1aVar.E.setAlpha(o1aVar.r);
                o1aVar.s.invalidate();
                o1aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    ul.e3(runnable);
                    return;
                }
                return;
            case 12:
                n5a n5aVar = (n5a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                n5aVar.s = f2;
                n5aVar.b.invalidate();
                n5aVar.c.invalidate();
                n5aVar.e();
                TextView textView = n5aVar.E;
                if (textView != null) {
                    textView.setAlpha(n5aVar.s);
                }
                if (n5aVar.T) {
                    n5aVar.O.invalidate();
                }
                if (!n5aVar.T && (m5aVar = n5aVar.O) != null && m5aVar.getSeekBarWaveform() != null) {
                    a6a seekBarWaveform = n5aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = n5aVar.s;
                    qd2 qd2Var2 = seekBarWaveform.n;
                    if (qd2Var2 != null) {
                        qd2Var2.invalidate();
                    }
                }
                i5a i5aVar = (i5a) obj;
                if (i5aVar != null) {
                    i5aVar.run();
                    return;
                }
                return;
            case 13:
                dgb dgbVar = (dgb) obj2;
                u1 u1Var = dgbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                dgbVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(ul.T1(0.9f, 1.0f, dgbVar.E));
                u1Var.setScaleY(ul.T1(0.9f, 1.0f, dgbVar.E));
                dgbVar.b.invalidate();
                xfb xfbVar = (xfb) obj;
                if (xfbVar != null) {
                    ul.e3(xfbVar);
                    return;
                }
                return;
            case 14:
                ((kjb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                f1c f1cVar = (f1c) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                f1cVar.y = f2;
                f1cVar.b.invalidate();
                f1cVar.c.invalidate();
                f1cVar.e();
                ga8 ga8Var = (ga8) obj;
                if (ga8Var != null) {
                    ga8Var.run();
                    return;
                }
                return;
        }
    }

    public ix(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public ix(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
