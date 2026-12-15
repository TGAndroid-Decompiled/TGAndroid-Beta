package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class p20 implements ov3 {
    public final byte a;
    public final Object b;

    public p20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(jza jzaVar, float f, float f2) {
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
                    jzaVar.d();
                    return;
                }
                return;
            case 3:
                u52 u52Var = (u52) obj;
                u52Var.y0 = f;
                u52Var.B0();
                return;
            case 4:
                gp4 gp4Var = (gp4) obj;
                float f3 = f / 1000.0f;
                j7a j7aVar = gp4Var.a;
                j7aVar.setPivotX(bm.M(28.0f));
                j7aVar.setPivotY(bm.M(28.0f));
                j7aVar.setScaleX(f3);
                j7aVar.setScaleY(f3);
                j7aVar.setAlpha(c4f.a(f3, 0.0f, 1.0f));
                gp4Var.invalidate();
                return;
            case 5:
                h56 h56Var = (h56) obj;
                float f4 = f / 1000.0f;
                h56Var.e1 = f4;
                h48 h48Var = h56Var.W0;
                h48Var.setAlpha(f4);
                h48Var.invalidate();
                h56Var.E0.invalidate();
                h56Var.V0.getTypefaceCell().setAlpha(1.0f - h56Var.e1);
                return;
            case 6:
                xn6 xn6Var = ((io6) obj).c0;
                if (xn6Var != null) {
                    int i2 = xn6.G;
                    View view = xn6Var.c;
                    ViewGroup viewGroup = xn6Var.b;
                    PointF pointF = xn6Var.E;
                    ysc.b(view, viewGroup, pointF);
                    tt4 tt4Var = xn6Var.h;
                    tt4Var.setTranslationX(pointF.x);
                    tt4Var.setTranslationY(pointF.y);
                    xn6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                gt7 gt7Var = (gt7) obj;
                boolean z = gt7Var.d;
                float f5 = gt7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    gt7Var.e = true;
                    gt7Var.c.d();
                    return;
                }
                gt7Var.a = f;
                gt7Var.g.y1();
                return;
            case 8:
                o58 o58Var = (o58) obj;
                float f6 = f / 1000.0f;
                o58Var.U0 = f6;
                h48 h48Var2 = o58Var.N0;
                h48Var2.setAlpha(f6);
                h48Var2.invalidate();
                o58Var.v0.invalidate();
                o58Var.M0.getTypefaceCell().setAlpha(1.0f - o58Var.U0);
                return;
            case 9:
                ((un7) obj).A();
                return;
            case 10:
                kb8 kb8Var = (kb8) obj;
                float f7 = f / 100.0f;
                kb8Var.b = f7;
                TextView textView = kb8Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                kb8Var.invalidate();
                return;
            case 11:
                jl8 jl8Var = (jl8) obj;
                jl8Var.c0 = f;
                jl8Var.e0 = f2;
                jl8Var.G();
                return;
            case 12:
                am8 am8Var = (am8) obj;
                if (am8Var.e > am8Var.f) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                upc upcVar = am8Var.s.q3;
                int measuredHeight = am8Var.getMeasuredHeight();
                upcVar.h = (int) (((am8Var.getMeasuredWidth() - bm.M(16.0f)) - f) - i);
                upcVar.i = measuredHeight;
                View view2 = upcVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                fl3 fl3Var = (fl3) obj;
                fl3Var.E = f / 1000.0f;
                fl3Var.invalidate();
                return;
            case 14:
                ((yz9) obj).k(f);
                return;
            case 15:
                x6a x6aVar = (x6a) obj;
                upc upcVar2 = x6aVar.r.P;
                int measuredHeight2 = x6aVar.getMeasuredHeight();
                upcVar2.h = (int) (((x6aVar.getMeasuredWidth() - bm.M(16.0f)) - f) - 0.0f);
                upcVar2.i = measuredHeight2;
                View view3 = upcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                tna tnaVar = (tna) obj;
                float f8 = f / 1000.0f;
                sva svaVar = tnaVar.c;
                svaVar.setAlpha(f8);
                ba9 ba9Var = tnaVar.b;
                float f9 = 1.0f - f8;
                ba9Var.setAlpha(f9);
                svaVar.setTranslationX(f9 * (-bm.M(10.0f)));
                ba9Var.setTranslationX(f8 * bm.M(10.0f));
                return;
            case 17:
                bhb bhbVar = (bhb) obj;
                bhbVar.d0 = f;
                bhbVar.f0 = f2;
                return;
            case 18:
                kcc kccVar = (kcc) obj;
                kccVar.L = f;
                kccVar.c();
                return;
            case 19:
                p3d p3dVar = (p3d) obj;
                p3dVar.e = f;
                p3dVar.setScaleX(f);
                p3dVar.setScaleY(f);
                return;
            case 20:
                j4d j4dVar = (j4d) obj;
                j4dVar.c0 = f;
                j4dVar.H0();
                return;
            default:
                ((i4d) obj).d.setConversionWobble(f);
                return;
        }
    }
}
