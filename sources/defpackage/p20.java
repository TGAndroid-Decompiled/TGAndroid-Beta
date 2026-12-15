package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class p20 implements rv3 {
    public final byte a;
    public final Object b;

    public p20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(pza pzaVar, float f, float f2) {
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
                    pzaVar.d();
                    return;
                }
                return;
            case 3:
                u52 u52Var = (u52) obj;
                u52Var.y0 = f;
                u52Var.B0();
                return;
            case 4:
                jp4 jp4Var = (jp4) obj;
                float f3 = f / 1000.0f;
                p7a p7aVar = jp4Var.a;
                p7aVar.setPivotX(bm.M(28.0f));
                p7aVar.setPivotY(bm.M(28.0f));
                p7aVar.setScaleX(f3);
                p7aVar.setScaleY(f3);
                p7aVar.setAlpha(q4f.a(f3, 0.0f, 1.0f));
                jp4Var.invalidate();
                return;
            case 5:
                m56 m56Var = (m56) obj;
                float f4 = f / 1000.0f;
                m56Var.e1 = f4;
                o48 o48Var = m56Var.W0;
                o48Var.setAlpha(f4);
                o48Var.invalidate();
                m56Var.E0.invalidate();
                m56Var.V0.getTypefaceCell().setAlpha(1.0f - m56Var.e1);
                return;
            case 6:
                co6 co6Var = ((no6) obj).c0;
                if (co6Var != null) {
                    int i2 = co6.G;
                    View view = co6Var.c;
                    ViewGroup viewGroup = co6Var.b;
                    PointF pointF = co6Var.E;
                    ktc.b(view, viewGroup, pointF);
                    wt4 wt4Var = co6Var.h;
                    wt4Var.setTranslationX(pointF.x);
                    wt4Var.setTranslationY(pointF.y);
                    co6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                mt7 mt7Var = (mt7) obj;
                boolean z = mt7Var.d;
                float f5 = mt7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    mt7Var.e = true;
                    mt7Var.c.d();
                    return;
                }
                mt7Var.a = f;
                mt7Var.g.y1();
                return;
            case 8:
                u58 u58Var = (u58) obj;
                float f6 = f / 1000.0f;
                u58Var.U0 = f6;
                o48 o48Var2 = u58Var.N0;
                o48Var2.setAlpha(f6);
                o48Var2.invalidate();
                u58Var.v0.invalidate();
                u58Var.M0.getTypefaceCell().setAlpha(1.0f - u58Var.U0);
                return;
            case 9:
                ((ao7) obj).A();
                return;
            case 10:
                qb8 qb8Var = (qb8) obj;
                float f7 = f / 100.0f;
                qb8Var.b = f7;
                TextView textView = qb8Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                qb8Var.invalidate();
                return;
            case 11:
                pl8 pl8Var = (pl8) obj;
                pl8Var.c0 = f;
                pl8Var.e0 = f2;
                pl8Var.G();
                return;
            case 12:
                gm8 gm8Var = (gm8) obj;
                if (gm8Var.e > gm8Var.f) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                gqc gqcVar = gm8Var.s.q3;
                int measuredHeight = gm8Var.getMeasuredHeight();
                gqcVar.h = (int) (((gm8Var.getMeasuredWidth() - bm.M(16.0f)) - f) - i);
                gqcVar.i = measuredHeight;
                View view2 = gqcVar.v;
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
                ((e0a) obj).k(f);
                return;
            case 15:
                d7a d7aVar = (d7a) obj;
                gqc gqcVar2 = d7aVar.r.P;
                int measuredHeight2 = d7aVar.getMeasuredHeight();
                gqcVar2.h = (int) (((d7aVar.getMeasuredWidth() - bm.M(16.0f)) - f) - 0.0f);
                gqcVar2.i = measuredHeight2;
                View view3 = gqcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                zna znaVar = (zna) obj;
                float f8 = f / 1000.0f;
                yva yvaVar = znaVar.c;
                yvaVar.setAlpha(f8);
                ha9 ha9Var = znaVar.b;
                float f9 = 1.0f - f8;
                ha9Var.setAlpha(f9);
                yvaVar.setTranslationX(f9 * (-bm.M(10.0f)));
                ha9Var.setTranslationX(f8 * bm.M(10.0f));
                return;
            case 17:
                hhb hhbVar = (hhb) obj;
                hhbVar.d0 = f;
                hhbVar.f0 = f2;
                return;
            case 18:
                vcc vccVar = (vcc) obj;
                vccVar.L = f;
                vccVar.c();
                return;
            case 19:
                d4d d4dVar = (d4d) obj;
                d4dVar.e = f;
                d4dVar.setScaleX(f);
                d4dVar.setScaleY(f);
                return;
            case 20:
                x4d x4dVar = (x4d) obj;
                x4dVar.c0 = f;
                x4dVar.H0();
                return;
            default:
                ((w4d) obj).d.setConversionWobble(f);
                return;
        }
    }
}
