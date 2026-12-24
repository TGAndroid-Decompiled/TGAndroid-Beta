package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class qy extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;
    public final Object d;

    public qy(Object obj, Object obj2, boolean z, byte b) {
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
        m8a m8aVar;
        oga ogaVar;
        byte b = this.a;
        int i = 8;
        float f2 = 1.0f;
        float f3 = 0.0f;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                sy syVar = (sy) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                syVar.y = f2;
                if (!syVar.n) {
                    syVar.A();
                }
                syVar.u();
                b1 b1Var = (b1) obj;
                if (b1Var != null) {
                    b1Var.run();
                }
                syVar.r();
                return;
            case 1:
                yx1 yx1Var = (yx1) obj2;
                if (!this.b) {
                    Bitmap bitmap = yx1Var.Z8;
                    if (bitmap != null) {
                        yx1Var.a9 = null;
                        yx1Var.b9 = null;
                        bitmap.recycle();
                        yx1Var.Z8 = null;
                    }
                    eg2 eg2Var = (eg2) obj;
                    if (eg2Var != null) {
                        eg2Var.invalidate();
                    }
                    yx1Var.Wb(null);
                    yx1Var.k9 = null;
                    yx1Var.q1.invalidate();
                    yx1Var.E0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                c5c c5cVar = ((jd2) obj2).S;
                if (this.b) {
                    i = 0;
                }
                c5cVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                ga3 ga3Var = (ga3) obj2;
                ga3Var.F.remove((ValueAnimator) obj);
                ga3Var.a(this.b);
                return;
            case 4:
                yl5 yl5Var = (yl5) obj2;
                xj5 xj5Var = yl5Var.r4;
                ym5 ym5Var = (ym5) obj;
                if (ym5Var != null) {
                    ym5Var.f = false;
                }
                j38.f(yl5Var.m1.a).j(yl5Var.R4);
                yl5Var.Q4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                yl5Var.V3 = f;
                yl5Var.S3.n = f;
                if (!z) {
                    yl5Var.K4.setAlpha(0);
                    yl5Var.N0();
                    if (yl5Var.W3.getParent() != null) {
                        yl5Var.b.removeView(yl5Var.W3);
                    }
                    yl5Var.W3 = null;
                    xj5Var.setVisibility(8);
                    yl5Var.X3 = false;
                    yl5Var.Q1.X = true;
                    yl5Var.T3.setVisibility(8);
                    if (yl5Var.k2) {
                        yl5Var.k2 = false;
                        yl5Var.z0(true);
                    }
                    ym5 ym5Var2 = yl5Var.N4;
                    if (ym5Var2 != null) {
                        ym5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    xj5Var.setAlpha(1.0f);
                    xj5Var.setScaleX(1.0f);
                    xj5Var.setScaleY(1.0f);
                    xj5Var.setTranslationX(0.0f);
                    xj5Var.setTranslationY(0.0f);
                }
                yl5Var.E0();
                yl5Var.b.invalidate();
                yl5Var.k1.invalidate();
                yl5Var.I1.invalidate();
                return;
            case 5:
                ym5 ym5Var3 = (ym5) obj2;
                ym5 ym5Var4 = (ym5) obj;
                ym5Var4.setScaleX(1.0f);
                ym5Var4.setScaleY(1.0f);
                ym5Var4.setAlpha(1.0f);
                if (this.b) {
                    ym5Var3.y.removeView(ym5Var4);
                    ym5Var3.e();
                }
                ym5Var4.setVisibility(8);
                return;
            case 6:
                o6b o6bVar = (o6b) obj;
                ev6 ev6Var = (ev6) obj2;
                if (!ev6Var.N && this.b) {
                    ev6Var.b2(true, true);
                }
                o6bVar.setVisibility(8);
                o6bVar.g();
                o6bVar.setX(0.0f);
                return;
            case 7:
                kz8 kz8Var = (kz8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                kz8Var.H = f2;
                kz8Var.c.invalidate();
                kz8Var.d.invalidate();
                kz8Var.e();
                cz8 cz8Var = (cz8) obj;
                if (cz8Var != null) {
                    cz8Var.run();
                    return;
                }
                return;
            case 8:
                eh9 eh9Var = (eh9) obj2;
                if (eh9Var.a0 == animator) {
                    eh9Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                mh9 mh9Var = (mh9) obj2;
                mh9Var.t0();
                bi9 bi9Var = mh9Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                bi9Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((e9a) obj2).S.n0 = null;
                if (!this.b && (m8aVar = (m8a) obj) != null) {
                    m8aVar.run();
                    return;
                }
                return;
            case 11:
                qca qcaVar = (qca) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                qcaVar.r = f3;
                qcaVar.H.setScaleX(cn.V1(0.8f, 1.0f, f3));
                qcaVar.H.setScaleY(cn.V1(0.8f, 1.0f, qcaVar.r));
                qcaVar.H.setAlpha(qcaVar.r);
                qcaVar.s.invalidate();
                qcaVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    cn.g3(runnable);
                    return;
                }
                return;
            case 12:
                pga pgaVar = (pga) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                pgaVar.s = f2;
                pgaVar.b.invalidate();
                pgaVar.c.invalidate();
                pgaVar.e();
                TextView textView = pgaVar.H;
                if (textView != null) {
                    textView.setAlpha(pgaVar.s);
                }
                if (pgaVar.W) {
                    pgaVar.R.invalidate();
                }
                if (!pgaVar.W && (ogaVar = pgaVar.R) != null && ogaVar.getSeekBarWaveform() != null) {
                    gha seekBarWaveform = pgaVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = pgaVar.s;
                    eg2 eg2Var2 = seekBarWaveform.n;
                    if (eg2Var2 != null) {
                        eg2Var2.invalidate();
                    }
                }
                kga kgaVar = (kga) obj;
                if (kgaVar != null) {
                    kgaVar.run();
                    return;
                }
                return;
            case 13:
                ksb ksbVar = (ksb) obj2;
                t1 t1Var = ksbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                ksbVar.H = f3;
                t1Var.setAlpha(f3);
                t1Var.setScaleX(cn.V1(0.9f, 1.0f, ksbVar.H));
                t1Var.setScaleY(cn.V1(0.9f, 1.0f, ksbVar.H));
                ksbVar.b.invalidate();
                esb esbVar = (esb) obj;
                if (esbVar != null) {
                    cn.g3(esbVar);
                    return;
                }
                return;
            case 14:
                ((svb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                kec kecVar = (kec) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                kecVar.y = f2;
                kecVar.b.invalidate();
                kecVar.c.invalidate();
                kecVar.e();
                ad8 ad8Var = (ad8) obj;
                if (ad8Var != null) {
                    ad8Var.run();
                    return;
                }
                return;
        }
    }

    public qy(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public qy(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
