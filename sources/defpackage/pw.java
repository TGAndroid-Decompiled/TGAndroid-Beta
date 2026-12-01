package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class pw extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;
    public final Object d;

    public pw(Object obj, Object obj2, boolean z, byte b) {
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
        fv9 fv9Var;
        e3a e3aVar;
        byte b = this.a;
        int i = 8;
        float f2 = 1.0f;
        float f3 = 0.0f;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                rw rwVar = (rw) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                rwVar.y = f2;
                if (!rwVar.n) {
                    rwVar.A();
                }
                rwVar.u();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                rwVar.r();
                return;
            case 1:
                ov1 ov1Var = (ov1) obj2;
                if (!this.b) {
                    Bitmap bitmap = ov1Var.T8;
                    if (bitmap != null) {
                        ov1Var.U8 = null;
                        ov1Var.V8 = null;
                        bitmap.recycle();
                        ov1Var.T8 = null;
                    }
                    yc2 yc2Var = (yc2) obj;
                    if (yc2Var != null) {
                        yc2Var.invalidate();
                    }
                    ov1Var.Nb(null);
                    ov1Var.e9 = null;
                    ov1Var.m1.invalidate();
                    ov1Var.A0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                xpb xpbVar = ((ha2) obj2).O;
                if (this.b) {
                    i = 0;
                }
                xpbVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                k63 k63Var = (k63) obj2;
                k63Var.F.remove((ValueAnimator) obj);
                k63Var.a(this.b);
                return;
            case 4:
                jc5 jc5Var = (jc5) obj2;
                ia5 ia5Var = jc5Var.o4;
                kd5 kd5Var = (kd5) obj;
                if (kd5Var != null) {
                    kd5Var.f = false;
                }
                or7.f(jc5Var.j1.a).j(jc5Var.O4);
                jc5Var.N4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                jc5Var.S3 = f;
                jc5Var.P3.n = f;
                if (!z) {
                    jc5Var.H4.setAlpha(0);
                    jc5Var.M0();
                    if (jc5Var.T3.getParent() != null) {
                        jc5Var.b.removeView(jc5Var.T3);
                    }
                    jc5Var.T3 = null;
                    ia5Var.setVisibility(8);
                    jc5Var.U3 = false;
                    jc5Var.N1.X = true;
                    jc5Var.Q3.setVisibility(8);
                    if (jc5Var.h2) {
                        jc5Var.h2 = false;
                        jc5Var.y0(true);
                    }
                    kd5 kd5Var2 = jc5Var.K4;
                    if (kd5Var2 != null) {
                        kd5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    ia5Var.setAlpha(1.0f);
                    ia5Var.setScaleX(1.0f);
                    ia5Var.setScaleY(1.0f);
                    ia5Var.setTranslationX(0.0f);
                    ia5Var.setTranslationY(0.0f);
                }
                jc5Var.D0();
                jc5Var.b.invalidate();
                jc5Var.h1.invalidate();
                jc5Var.F1.invalidate();
                return;
            case 5:
                kd5 kd5Var3 = (kd5) obj2;
                kd5 kd5Var4 = (kd5) obj;
                kd5Var4.setScaleX(1.0f);
                kd5Var4.setScaleY(1.0f);
                kd5Var4.setAlpha(1.0f);
                if (this.b) {
                    kd5Var3.y.removeView(kd5Var4);
                    kd5Var3.e();
                }
                kd5Var4.setVisibility(8);
                return;
            case 6:
                csa csaVar = (csa) obj;
                xk6 xk6Var = (xk6) obj2;
                if (!xk6Var.K && this.b) {
                    xk6Var.K1(true, true);
                }
                csaVar.setVisibility(8);
                csaVar.g();
                csaVar.setX(0.0f);
                return;
            case 7:
                an8 an8Var = (an8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                an8Var.E = f2;
                an8Var.c.invalidate();
                an8Var.d.invalidate();
                an8Var.e();
                rm8 rm8Var = (rm8) obj;
                if (rm8Var != null) {
                    rm8Var.run();
                    return;
                }
                return;
            case 8:
                d49 d49Var = (d49) obj2;
                if (d49Var.U == animator) {
                    d49Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                l49 l49Var = (l49) obj2;
                l49Var.m0();
                z49 z49Var = l49Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                z49Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((xv9) obj2).P.k0 = null;
                if (!this.b && (fv9Var = (fv9) obj) != null) {
                    fv9Var.run();
                    return;
                }
                return;
            case 11:
                gz9 gz9Var = (gz9) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                gz9Var.r = f3;
                gz9Var.E.setScaleX(gl.S1(0.8f, 1.0f, f3));
                gz9Var.E.setScaleY(gl.S1(0.8f, 1.0f, gz9Var.r));
                gz9Var.E.setAlpha(gz9Var.r);
                gz9Var.s.invalidate();
                gz9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    gl.d3(runnable);
                    return;
                }
                return;
            case 12:
                f3a f3aVar = (f3a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                f3aVar.s = f2;
                f3aVar.b.invalidate();
                f3aVar.c.invalidate();
                f3aVar.e();
                TextView textView = f3aVar.E;
                if (textView != null) {
                    textView.setAlpha(f3aVar.s);
                }
                if (f3aVar.T) {
                    f3aVar.O.invalidate();
                }
                if (!f3aVar.T && (e3aVar = f3aVar.O) != null && e3aVar.getSeekBarWaveform() != null) {
                    s3a seekBarWaveform = f3aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = f3aVar.s;
                    yc2 yc2Var2 = seekBarWaveform.n;
                    if (yc2Var2 != null) {
                        yc2Var2.invalidate();
                    }
                }
                a3a a3aVar = (a3a) obj;
                if (a3aVar != null) {
                    a3aVar.run();
                    return;
                }
                return;
            case 13:
                mdb mdbVar = (mdb) obj2;
                u1 u1Var = mdbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                mdbVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(gl.S1(0.9f, 1.0f, mdbVar.E));
                u1Var.setScaleY(gl.S1(0.9f, 1.0f, mdbVar.E));
                mdbVar.b.invalidate();
                gdb gdbVar = (gdb) obj;
                if (gdbVar != null) {
                    gl.d3(gdbVar);
                    return;
                }
                return;
            case 14:
                ((vgb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                qyb qybVar = (qyb) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                qybVar.y = f2;
                qybVar.b.invalidate();
                qybVar.c.invalidate();
                qybVar.e();
                b88 b88Var = (b88) obj;
                if (b88Var != null) {
                    b88Var.run();
                    return;
                }
                return;
        }
    }

    public pw(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public pw(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
