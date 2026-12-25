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
        m7a m7aVar;
        pfa pfaVar;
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
                wx1 wx1Var = (wx1) obj2;
                if (!this.b) {
                    Bitmap bitmap = wx1Var.Z8;
                    if (bitmap != null) {
                        wx1Var.a9 = null;
                        wx1Var.b9 = null;
                        bitmap.recycle();
                        wx1Var.Z8 = null;
                    }
                    dg2 dg2Var = (dg2) obj;
                    if (dg2Var != null) {
                        dg2Var.invalidate();
                    }
                    wx1Var.Xb(null);
                    wx1Var.k9 = null;
                    wx1Var.q1.invalidate();
                    wx1Var.E0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                w3c w3cVar = ((id2) obj2).S;
                if (this.b) {
                    i = 0;
                }
                w3cVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                ea3 ea3Var = (ea3) obj2;
                ea3Var.F.remove((ValueAnimator) obj);
                ea3Var.a(this.b);
                return;
            case 4:
                ul5 ul5Var = (ul5) obj2;
                tj5 tj5Var = ul5Var.r4;
                um5 um5Var = (um5) obj;
                if (um5Var != null) {
                    um5Var.f = false;
                }
                v28.f(ul5Var.m1.a).j(ul5Var.R4);
                ul5Var.Q4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ul5Var.V3 = f;
                ul5Var.S3.n = f;
                if (!z) {
                    ul5Var.K4.setAlpha(0);
                    ul5Var.N0();
                    if (ul5Var.W3.getParent() != null) {
                        ul5Var.b.removeView(ul5Var.W3);
                    }
                    ul5Var.W3 = null;
                    tj5Var.setVisibility(8);
                    ul5Var.X3 = false;
                    ul5Var.Q1.X = true;
                    ul5Var.T3.setVisibility(8);
                    if (ul5Var.k2) {
                        ul5Var.k2 = false;
                        ul5Var.z0(true);
                    }
                    um5 um5Var2 = ul5Var.N4;
                    if (um5Var2 != null) {
                        um5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    tj5Var.setAlpha(1.0f);
                    tj5Var.setScaleX(1.0f);
                    tj5Var.setScaleY(1.0f);
                    tj5Var.setTranslationX(0.0f);
                    tj5Var.setTranslationY(0.0f);
                }
                ul5Var.E0();
                ul5Var.b.invalidate();
                ul5Var.k1.invalidate();
                ul5Var.I1.invalidate();
                return;
            case 5:
                um5 um5Var3 = (um5) obj2;
                um5 um5Var4 = (um5) obj;
                um5Var4.setScaleX(1.0f);
                um5Var4.setScaleY(1.0f);
                um5Var4.setAlpha(1.0f);
                if (this.b) {
                    um5Var3.y.removeView(um5Var4);
                    um5Var3.e();
                }
                um5Var4.setVisibility(8);
                return;
            case 6:
                p5b p5bVar = (p5b) obj;
                bv6 bv6Var = (bv6) obj2;
                if (!bv6Var.N && this.b) {
                    bv6Var.b2(true, true);
                }
                p5bVar.setVisibility(8);
                p5bVar.g();
                p5bVar.setX(0.0f);
                return;
            case 7:
                ky8 ky8Var = (ky8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                ky8Var.H = f2;
                ky8Var.c.invalidate();
                ky8Var.d.invalidate();
                ky8Var.e();
                cy8 cy8Var = (cy8) obj;
                if (cy8Var != null) {
                    cy8Var.run();
                    return;
                }
                return;
            case 8:
                dg9 dg9Var = (dg9) obj2;
                if (dg9Var.a0 == animator) {
                    dg9Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                ng9 ng9Var = (ng9) obj2;
                ng9Var.t0();
                bh9 bh9Var = ng9Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                bh9Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((e8a) obj2).S.n0 = null;
                if (!this.b && (m7aVar = (m7a) obj) != null) {
                    m7aVar.run();
                    return;
                }
                return;
            case 11:
                qba qbaVar = (qba) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                qbaVar.r = f3;
                qbaVar.H.setScaleX(cn.V1(0.8f, 1.0f, f3));
                qbaVar.H.setScaleY(cn.V1(0.8f, 1.0f, qbaVar.r));
                qbaVar.H.setAlpha(qbaVar.r);
                qbaVar.s.invalidate();
                qbaVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    cn.g3(runnable);
                    return;
                }
                return;
            case 12:
                qfa qfaVar = (qfa) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                qfaVar.s = f2;
                qfaVar.b.invalidate();
                qfaVar.c.invalidate();
                qfaVar.e();
                TextView textView = qfaVar.H;
                if (textView != null) {
                    textView.setAlpha(qfaVar.s);
                }
                if (qfaVar.W) {
                    qfaVar.R.invalidate();
                }
                if (!qfaVar.W && (pfaVar = qfaVar.R) != null && pfaVar.getSeekBarWaveform() != null) {
                    gga seekBarWaveform = qfaVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = qfaVar.s;
                    dg2 dg2Var2 = seekBarWaveform.n;
                    if (dg2Var2 != null) {
                        dg2Var2.invalidate();
                    }
                }
                kfa kfaVar = (kfa) obj;
                if (kfaVar != null) {
                    kfaVar.run();
                    return;
                }
                return;
            case 13:
                mrb mrbVar = (mrb) obj2;
                t1 t1Var = mrbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                mrbVar.H = f3;
                t1Var.setAlpha(f3);
                t1Var.setScaleX(cn.V1(0.9f, 1.0f, mrbVar.H));
                t1Var.setScaleY(cn.V1(0.9f, 1.0f, mrbVar.H));
                mrbVar.b.invalidate();
                frb frbVar = (frb) obj;
                if (frbVar != null) {
                    cn.g3(frbVar);
                    return;
                }
                return;
            case 14:
                ((uub) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                adc adcVar = (adc) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                adcVar.y = f2;
                adcVar.b.invalidate();
                adcVar.c.invalidate();
                adcVar.e();
                mj8 mj8Var = (mj8) obj;
                if (mj8Var != null) {
                    mj8Var.run();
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
