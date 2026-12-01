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
        ev9 ev9Var;
        d3a d3aVar;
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
                    ov1Var.Mb(null);
                    ov1Var.e9 = null;
                    ov1Var.m1.invalidate();
                    ov1Var.A0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                vpb vpbVar = ((ha2) obj2).O;
                if (this.b) {
                    i = 0;
                }
                vpbVar.setVisibility(i);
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
                ja5 ja5Var = jc5Var.o4;
                ld5 ld5Var = (ld5) obj;
                if (ld5Var != null) {
                    ld5Var.f = false;
                }
                nr7.f(jc5Var.j1.a).j(jc5Var.O4);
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
                    ja5Var.setVisibility(8);
                    jc5Var.U3 = false;
                    jc5Var.N1.X = true;
                    jc5Var.Q3.setVisibility(8);
                    if (jc5Var.h2) {
                        jc5Var.h2 = false;
                        jc5Var.y0(true);
                    }
                    ld5 ld5Var2 = jc5Var.K4;
                    if (ld5Var2 != null) {
                        ld5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    ja5Var.setAlpha(1.0f);
                    ja5Var.setScaleX(1.0f);
                    ja5Var.setScaleY(1.0f);
                    ja5Var.setTranslationX(0.0f);
                    ja5Var.setTranslationY(0.0f);
                }
                jc5Var.D0();
                jc5Var.b.invalidate();
                jc5Var.h1.invalidate();
                jc5Var.F1.invalidate();
                return;
            case 5:
                ld5 ld5Var3 = (ld5) obj2;
                ld5 ld5Var4 = (ld5) obj;
                ld5Var4.setScaleX(1.0f);
                ld5Var4.setScaleY(1.0f);
                ld5Var4.setAlpha(1.0f);
                if (this.b) {
                    ld5Var3.y.removeView(ld5Var4);
                    ld5Var3.e();
                }
                ld5Var4.setVisibility(8);
                return;
            case 6:
                bsa bsaVar = (bsa) obj;
                yk6 yk6Var = (yk6) obj2;
                if (!yk6Var.K && this.b) {
                    yk6Var.J1(true, true);
                }
                bsaVar.setVisibility(8);
                bsaVar.g();
                bsaVar.setX(0.0f);
                return;
            case 7:
                zm8 zm8Var = (zm8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                zm8Var.E = f2;
                zm8Var.c.invalidate();
                zm8Var.d.invalidate();
                zm8Var.e();
                qm8 qm8Var = (qm8) obj;
                if (qm8Var != null) {
                    qm8Var.run();
                    return;
                }
                return;
            case 8:
                a49 a49Var = (a49) obj2;
                if (a49Var.U == animator) {
                    a49Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                j49 j49Var = (j49) obj2;
                j49Var.l0();
                x49 x49Var = j49Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                x49Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((wv9) obj2).P.k0 = null;
                if (!this.b && (ev9Var = (ev9) obj) != null) {
                    ev9Var.run();
                    return;
                }
                return;
            case 11:
                fz9 fz9Var = (fz9) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                fz9Var.r = f3;
                fz9Var.E.setScaleX(gl.S1(0.8f, 1.0f, f3));
                fz9Var.E.setScaleY(gl.S1(0.8f, 1.0f, fz9Var.r));
                fz9Var.E.setAlpha(fz9Var.r);
                fz9Var.s.invalidate();
                fz9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    gl.d3(runnable);
                    return;
                }
                return;
            case 12:
                e3a e3aVar = (e3a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                e3aVar.s = f2;
                e3aVar.b.invalidate();
                e3aVar.c.invalidate();
                e3aVar.e();
                TextView textView = e3aVar.E;
                if (textView != null) {
                    textView.setAlpha(e3aVar.s);
                }
                if (e3aVar.T) {
                    e3aVar.O.invalidate();
                }
                if (!e3aVar.T && (d3aVar = e3aVar.O) != null && d3aVar.getSeekBarWaveform() != null) {
                    r3a seekBarWaveform = e3aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = e3aVar.s;
                    yc2 yc2Var2 = seekBarWaveform.n;
                    if (yc2Var2 != null) {
                        yc2Var2.invalidate();
                    }
                }
                z2a z2aVar = (z2a) obj;
                if (z2aVar != null) {
                    z2aVar.run();
                    return;
                }
                return;
            case 13:
                ldb ldbVar = (ldb) obj2;
                u1 u1Var = ldbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                ldbVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(gl.S1(0.9f, 1.0f, ldbVar.E));
                u1Var.setScaleY(gl.S1(0.9f, 1.0f, ldbVar.E));
                ldbVar.b.invalidate();
                fdb fdbVar = (fdb) obj;
                if (fdbVar != null) {
                    gl.d3(fdbVar);
                    return;
                }
                return;
            case 14:
                ((ugb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                oyb oybVar = (oyb) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                oybVar.y = f2;
                oybVar.b.invalidate();
                oybVar.c.invalidate();
                oybVar.e();
                a88 a88Var = (a88) obj;
                if (a88Var != null) {
                    a88Var.run();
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
