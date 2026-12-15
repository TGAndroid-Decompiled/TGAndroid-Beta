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
    public final void a(nza nzaVar, float f, float f2) {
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
                    nzaVar.d();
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
                n7a n7aVar = jp4Var.a;
                n7aVar.setPivotX(bm.M(28.0f));
                n7aVar.setPivotY(bm.M(28.0f));
                n7aVar.setScaleX(f3);
                n7aVar.setScaleY(f3);
                n7aVar.setAlpha(o4f.a(f3, 0.0f, 1.0f));
                jp4Var.invalidate();
                return;
            case 5:
                k56 k56Var = (k56) obj;
                float f4 = f / 1000.0f;
                k56Var.e1 = f4;
                m48 m48Var = k56Var.W0;
                m48Var.setAlpha(f4);
                m48Var.invalidate();
                k56Var.E0.invalidate();
                k56Var.V0.getTypefaceCell().setAlpha(1.0f - k56Var.e1);
                return;
            case 6:
                ao6 ao6Var = ((lo6) obj).c0;
                if (ao6Var != null) {
                    int i2 = ao6.G;
                    View view = ao6Var.c;
                    ViewGroup viewGroup = ao6Var.b;
                    PointF pointF = ao6Var.E;
                    itc.b(view, viewGroup, pointF);
                    wt4 wt4Var = ao6Var.h;
                    wt4Var.setTranslationX(pointF.x);
                    wt4Var.setTranslationY(pointF.y);
                    ao6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                kt7 kt7Var = (kt7) obj;
                boolean z = kt7Var.d;
                float f5 = kt7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    kt7Var.e = true;
                    kt7Var.c.d();
                    return;
                }
                kt7Var.a = f;
                kt7Var.g.y1();
                return;
            case 8:
                s58 s58Var = (s58) obj;
                float f6 = f / 1000.0f;
                s58Var.U0 = f6;
                m48 m48Var2 = s58Var.N0;
                m48Var2.setAlpha(f6);
                m48Var2.invalidate();
                s58Var.v0.invalidate();
                s58Var.M0.getTypefaceCell().setAlpha(1.0f - s58Var.U0);
                return;
            case 9:
                ((yn7) obj).A();
                return;
            case 10:
                ob8 ob8Var = (ob8) obj;
                float f7 = f / 100.0f;
                ob8Var.b = f7;
                TextView textView = ob8Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                ob8Var.invalidate();
                return;
            case 11:
                nl8 nl8Var = (nl8) obj;
                nl8Var.c0 = f;
                nl8Var.e0 = f2;
                nl8Var.G();
                return;
            case 12:
                em8 em8Var = (em8) obj;
                if (em8Var.e > em8Var.f) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                eqc eqcVar = em8Var.s.q3;
                int measuredHeight = em8Var.getMeasuredHeight();
                eqcVar.h = (int) (((em8Var.getMeasuredWidth() - bm.M(16.0f)) - f) - i);
                eqcVar.i = measuredHeight;
                View view2 = eqcVar.v;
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
                ((c0a) obj).k(f);
                return;
            case 15:
                b7a b7aVar = (b7a) obj;
                eqc eqcVar2 = b7aVar.r.P;
                int measuredHeight2 = b7aVar.getMeasuredHeight();
                eqcVar2.h = (int) (((b7aVar.getMeasuredWidth() - bm.M(16.0f)) - f) - 0.0f);
                eqcVar2.i = measuredHeight2;
                View view3 = eqcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                xna xnaVar = (xna) obj;
                float f8 = f / 1000.0f;
                wva wvaVar = xnaVar.c;
                wvaVar.setAlpha(f8);
                fa9 fa9Var = xnaVar.b;
                float f9 = 1.0f - f8;
                fa9Var.setAlpha(f9);
                wvaVar.setTranslationX(f9 * (-bm.M(10.0f)));
                fa9Var.setTranslationX(f8 * bm.M(10.0f));
                return;
            case 17:
                fhb fhbVar = (fhb) obj;
                fhbVar.d0 = f;
                fhbVar.f0 = f2;
                return;
            case 18:
                tcc tccVar = (tcc) obj;
                tccVar.L = f;
                tccVar.c();
                return;
            case 19:
                b4d b4dVar = (b4d) obj;
                b4dVar.e = f;
                b4dVar.setScaleX(f);
                b4dVar.setScaleY(f);
                return;
            case 20:
                v4d v4dVar = (v4d) obj;
                v4dVar.c0 = f;
                v4dVar.H0();
                return;
            default:
                ((u4d) obj).d.setConversionWobble(f);
                return;
        }
    }
}
