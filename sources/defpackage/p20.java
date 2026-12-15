package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class p20 implements qv3 {
    public final byte a;
    public final Object b;

    public p20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(mza mzaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p30) obj).I1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                e41 e41Var = (e41) obj;
                e41Var.p = (int) f;
                e41Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((i31) obj).getWidth()) {
                    mzaVar.d();
                    return;
                }
                return;
            case 3:
                u52 u52Var = (u52) obj;
                u52Var.y0 = f;
                u52Var.B0();
                return;
            case 4:
                ip4 ip4Var = (ip4) obj;
                float f3 = f / 1000.0f;
                m7a m7aVar = ip4Var.a;
                m7aVar.setPivotX(bm.M(28.0f));
                m7aVar.setPivotY(bm.M(28.0f));
                m7aVar.setScaleX(f3);
                m7aVar.setScaleY(f3);
                m7aVar.setAlpha(m4f.a(f3, 0.0f, 1.0f));
                ip4Var.invalidate();
                return;
            case 5:
                j56 j56Var = (j56) obj;
                float f4 = f / 1000.0f;
                j56Var.e1 = f4;
                l48 l48Var = j56Var.W0;
                l48Var.setAlpha(f4);
                l48Var.invalidate();
                j56Var.E0.invalidate();
                j56Var.V0.getTypefaceCell().setAlpha(1.0f - j56Var.e1);
                return;
            case 6:
                zn6 zn6Var = ((ko6) obj).c0;
                if (zn6Var != null) {
                    int i2 = zn6.G;
                    View view = zn6Var.c;
                    ViewGroup viewGroup = zn6Var.b;
                    PointF pointF = zn6Var.E;
                    gtc.b(view, viewGroup, pointF);
                    vt4 vt4Var = zn6Var.h;
                    vt4Var.setTranslationX(pointF.x);
                    vt4Var.setTranslationY(pointF.y);
                    zn6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                jt7 jt7Var = (jt7) obj;
                boolean z = jt7Var.d;
                float f5 = jt7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    jt7Var.e = true;
                    jt7Var.c.d();
                    return;
                }
                jt7Var.a = f;
                jt7Var.g.y1();
                return;
            case 8:
                r58 r58Var = (r58) obj;
                float f6 = f / 1000.0f;
                r58Var.U0 = f6;
                l48 l48Var2 = r58Var.N0;
                l48Var2.setAlpha(f6);
                l48Var2.invalidate();
                r58Var.v0.invalidate();
                r58Var.M0.getTypefaceCell().setAlpha(1.0f - r58Var.U0);
                return;
            case 9:
                ((xn7) obj).A();
                return;
            case 10:
                nb8 nb8Var = (nb8) obj;
                float f7 = f / 100.0f;
                nb8Var.b = f7;
                TextView textView = nb8Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                nb8Var.invalidate();
                return;
            case 11:
                ml8 ml8Var = (ml8) obj;
                ml8Var.c0 = f;
                ml8Var.e0 = f2;
                ml8Var.G();
                return;
            case 12:
                dm8 dm8Var = (dm8) obj;
                if (dm8Var.e > dm8Var.f) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                cqc cqcVar = dm8Var.s.q3;
                int measuredHeight = dm8Var.getMeasuredHeight();
                cqcVar.h = (int) (((dm8Var.getMeasuredWidth() - bm.M(16.0f)) - f) - i);
                cqcVar.i = measuredHeight;
                View view2 = cqcVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                gl3 gl3Var = (gl3) obj;
                gl3Var.E = f / 1000.0f;
                gl3Var.invalidate();
                return;
            case 14:
                ((b0a) obj).k(f);
                return;
            case 15:
                a7a a7aVar = (a7a) obj;
                cqc cqcVar2 = a7aVar.r.P;
                int measuredHeight2 = a7aVar.getMeasuredHeight();
                cqcVar2.h = (int) (((a7aVar.getMeasuredWidth() - bm.M(16.0f)) - f) - 0.0f);
                cqcVar2.i = measuredHeight2;
                View view3 = cqcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                wna wnaVar = (wna) obj;
                float f8 = f / 1000.0f;
                vva vvaVar = wnaVar.c;
                vvaVar.setAlpha(f8);
                ea9 ea9Var = wnaVar.b;
                float f9 = 1.0f - f8;
                ea9Var.setAlpha(f9);
                vvaVar.setTranslationX(f9 * (-bm.M(10.0f)));
                ea9Var.setTranslationX(f8 * bm.M(10.0f));
                return;
            case 17:
                ehb ehbVar = (ehb) obj;
                ehbVar.d0 = f;
                ehbVar.f0 = f2;
                return;
            case 18:
                rcc rccVar = (rcc) obj;
                rccVar.L = f;
                rccVar.c();
                return;
            case 19:
                z3d z3dVar = (z3d) obj;
                z3dVar.e = f;
                z3dVar.setScaleX(f);
                z3dVar.setScaleY(f);
                return;
            case 20:
                t4d t4dVar = (t4d) obj;
                t4dVar.c0 = f;
                t4dVar.H0();
                return;
            default:
                ((s4d) obj).d.setConversionWobble(f);
                return;
        }
    }
}
