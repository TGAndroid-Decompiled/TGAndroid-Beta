package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class qw extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;
    public final Object d;

    public qw(Object obj, Object obj2, boolean z, byte b) {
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
        vs9 vs9Var;
        u0a u0aVar;
        byte b = this.a;
        int i = 8;
        float f2 = 1.0f;
        float f3 = 0.0f;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                sw swVar = (sw) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                swVar.y = f2;
                if (!swVar.n) {
                    swVar.A();
                }
                swVar.t();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                swVar.r();
                return;
            case 1:
                cv1 cv1Var = (cv1) obj2;
                if (!this.b) {
                    Bitmap bitmap = cv1Var.S8;
                    if (bitmap != null) {
                        cv1Var.T8 = null;
                        cv1Var.U8 = null;
                        bitmap.recycle();
                        cv1Var.S8 = null;
                    }
                    ec2 ec2Var = (ec2) obj;
                    if (ec2Var != null) {
                        ec2Var.invalidate();
                    }
                    cv1Var.Mb(null);
                    cv1Var.d9 = null;
                    cv1Var.m1.invalidate();
                    cv1Var.A0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                hnb hnbVar = ((m92) obj2).O;
                if (this.b) {
                    i = 0;
                }
                hnbVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                n53 n53Var = (n53) obj2;
                n53Var.F.remove((ValueAnimator) obj);
                n53Var.a(this.b);
                return;
            case 4:
                ha5 ha5Var = (ha5) obj2;
                h85 h85Var = ha5Var.s4;
                hb5 hb5Var = (hb5) obj;
                if (hb5Var != null) {
                    hb5Var.f = false;
                }
                ep7.f(ha5Var.n1.a).j(ha5Var.S4);
                ha5Var.R4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ha5Var.W3 = f;
                ha5Var.T3.n = f;
                if (!z) {
                    ha5Var.L4.setAlpha(0);
                    ha5Var.S0();
                    if (ha5Var.X3.getParent() != null) {
                        ha5Var.b.removeView(ha5Var.X3);
                    }
                    ha5Var.X3 = null;
                    h85Var.setVisibility(8);
                    ha5Var.Y3 = false;
                    ha5Var.R1.X = true;
                    ha5Var.U3.setVisibility(8);
                    if (ha5Var.l2) {
                        ha5Var.l2 = false;
                        ha5Var.E0(true);
                    }
                    hb5 hb5Var2 = ha5Var.O4;
                    if (hb5Var2 != null) {
                        hb5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    h85Var.setAlpha(1.0f);
                    h85Var.setScaleX(1.0f);
                    h85Var.setScaleY(1.0f);
                    h85Var.setTranslationX(0.0f);
                    h85Var.setTranslationY(0.0f);
                }
                ha5Var.J0();
                ha5Var.b.invalidate();
                ha5Var.l1.invalidate();
                ha5Var.J1.invalidate();
                return;
            case 5:
                hb5 hb5Var3 = (hb5) obj2;
                hb5 hb5Var4 = (hb5) obj;
                hb5Var4.setScaleX(1.0f);
                hb5Var4.setScaleY(1.0f);
                hb5Var4.setAlpha(1.0f);
                if (this.b) {
                    hb5Var3.y.removeView(hb5Var4);
                    hb5Var3.e();
                }
                hb5Var4.setVisibility(8);
                return;
            case 6:
                ppa ppaVar = (ppa) obj;
                vi6 vi6Var = (vi6) obj2;
                if (!vi6Var.K && this.b) {
                    vi6Var.J1(true, true);
                }
                ppaVar.setVisibility(8);
                ppaVar.g();
                ppaVar.setX(0.0f);
                return;
            case 7:
                lk8 lk8Var = (lk8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                lk8Var.E = f2;
                lk8Var.c.invalidate();
                lk8Var.d.invalidate();
                lk8Var.e();
                dk8 dk8Var = (dk8) obj;
                if (dk8Var != null) {
                    dk8Var.run();
                    return;
                }
                return;
            case 8:
                q19 q19Var = (q19) obj2;
                if (q19Var.U == animator) {
                    q19Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                z19 z19Var = (z19) obj2;
                z19Var.k0();
                n29 n29Var = z19Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                n29Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((nt9) obj2).P.k0 = null;
                if (!this.b && (vs9Var = (vs9) obj) != null) {
                    vs9Var.run();
                    return;
                }
                return;
            case 11:
                ww9 ww9Var = (ww9) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                ww9Var.r = f3;
                ww9Var.E.setScaleX(gl.S1(0.8f, 1.0f, f3));
                ww9Var.E.setScaleY(gl.S1(0.8f, 1.0f, ww9Var.r));
                ww9Var.E.setAlpha(ww9Var.r);
                ww9Var.s.invalidate();
                ww9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    gl.d3(runnable);
                    return;
                }
                return;
            case 12:
                v0a v0aVar = (v0a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                v0aVar.s = f2;
                v0aVar.b.invalidate();
                v0aVar.c.invalidate();
                v0aVar.e();
                TextView textView = v0aVar.E;
                if (textView != null) {
                    textView.setAlpha(v0aVar.s);
                }
                if (v0aVar.T) {
                    v0aVar.O.invalidate();
                }
                if (!v0aVar.T && (u0aVar = v0aVar.O) != null && u0aVar.getSeekBarWaveform() != null) {
                    i1a seekBarWaveform = v0aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = v0aVar.s;
                    ec2 ec2Var2 = seekBarWaveform.n;
                    if (ec2Var2 != null) {
                        ec2Var2.invalidate();
                    }
                }
                q0a q0aVar = (q0a) obj;
                if (q0aVar != null) {
                    q0aVar.run();
                    return;
                }
                return;
            case 13:
                abb abbVar = (abb) obj2;
                u1 u1Var = abbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                abbVar.E = f3;
                u1Var.setAlpha(f3);
                u1Var.setScaleX(gl.S1(0.9f, 1.0f, abbVar.E));
                u1Var.setScaleY(gl.S1(0.9f, 1.0f, abbVar.E));
                abbVar.b.invalidate();
                uab uabVar = (uab) obj;
                if (uabVar != null) {
                    gl.d3(uabVar);
                    return;
                }
                return;
            case 14:
                ((jeb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                bwb bwbVar = (bwb) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                bwbVar.y = f2;
                bwbVar.b.invalidate();
                bwbVar.c.invalidate();
                bwbVar.e();
                q58 q58Var = (q58) obj;
                if (q58Var != null) {
                    q58Var.run();
                    return;
                }
                return;
        }
    }

    public qw(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public qw(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
