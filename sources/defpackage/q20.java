package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class q20 implements cv3 {
    public final byte a;
    public final Object b;

    public q20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(fya fyaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((q30) obj).I1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                e41 e41Var = (e41) obj;
                e41Var.p = (int) f;
                e41Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((i31) obj).getWidth()) {
                    fyaVar.d();
                    return;
                }
                return;
            case 3:
                y52 y52Var = (y52) obj;
                y52Var.y0 = f;
                y52Var.A0();
                return;
            case 4:
                uo4 uo4Var = (uo4) obj;
                float f3 = f / 1000.0f;
                pu puVar = uo4Var.a;
                puVar.setPivotX(bm.M(28.0f));
                puVar.setPivotY(bm.M(28.0f));
                puVar.setScaleX(f3);
                puVar.setScaleY(f3);
                puVar.setAlpha(r2f.a(f3, 0.0f, 1.0f));
                uo4Var.invalidate();
                return;
            case 5:
                o46 o46Var = (o46) obj;
                float f4 = f / 1000.0f;
                o46Var.d1 = f4;
                q38 q38Var = o46Var.V0;
                q38Var.setAlpha(f4);
                q38Var.invalidate();
                o46Var.D0.invalidate();
                o46Var.U0.getTypefaceCell().setAlpha(1.0f - o46Var.d1);
                return;
            case 6:
                bn6 bn6Var = ((nn6) obj).c0;
                if (bn6Var != null) {
                    int i2 = bn6.G;
                    View view = bn6Var.c;
                    ViewGroup viewGroup = bn6Var.b;
                    PointF pointF = bn6Var.E;
                    prc.b(view, viewGroup, pointF);
                    it4 it4Var = bn6Var.h;
                    it4Var.setTranslationX(pointF.x);
                    it4Var.setTranslationY(pointF.y);
                    bn6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                ws7 ws7Var = (ws7) obj;
                boolean z = ws7Var.d;
                float f5 = ws7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    ws7Var.e = true;
                    ws7Var.c.d();
                    return;
                }
                ws7Var.a = f;
                ws7Var.g.x1();
                return;
            case 8:
                y48 y48Var = (y48) obj;
                float f6 = f / 1000.0f;
                y48Var.T0 = f6;
                q38 q38Var2 = y48Var.M0;
                q38Var2.setAlpha(f6);
                q38Var2.invalidate();
                y48Var.u0.invalidate();
                y48Var.L0.getTypefaceCell().setAlpha(1.0f - y48Var.T0);
                return;
            case 9:
                ((kn7) obj).z();
                return;
            case 10:
                ra8 ra8Var = (ra8) obj;
                float f7 = f / 100.0f;
                ra8Var.b = f7;
                TextView textView = ra8Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                ra8Var.invalidate();
                return;
            case 11:
                sk8 sk8Var = (sk8) obj;
                sk8Var.c0 = f;
                sk8Var.e0 = f2;
                sk8Var.G();
                return;
            case 12:
                jl8 jl8Var = (jl8) obj;
                if (jl8Var.e > jl8Var.f) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                loc locVar = jl8Var.s.q3;
                int measuredHeight = jl8Var.getMeasuredHeight();
                locVar.h = (int) (((jl8Var.getMeasuredWidth() - bm.M(16.0f)) - f) - i);
                locVar.i = measuredHeight;
                View view2 = locVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                tk3 tk3Var = (tk3) obj;
                tk3Var.E = f / 1000.0f;
                tk3Var.invalidate();
                return;
            case 14:
                ((cz9) obj).k(f);
                return;
            case 15:
                b6a b6aVar = (b6a) obj;
                loc locVar2 = b6aVar.r.P;
                int measuredHeight2 = b6aVar.getMeasuredHeight();
                locVar2.h = (int) (((b6aVar.getMeasuredWidth() - bm.M(16.0f)) - f) - 0.0f);
                locVar2.i = measuredHeight2;
                View view3 = locVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                qma qmaVar = (qma) obj;
                float f8 = f / 1000.0f;
                qua quaVar = qmaVar.c;
                quaVar.setAlpha(f8);
                j99 j99Var = qmaVar.b;
                float f9 = 1.0f - f8;
                j99Var.setAlpha(f9);
                quaVar.setTranslationX(f9 * (-bm.M(10.0f)));
                j99Var.setTranslationX(f8 * bm.M(10.0f));
                return;
            case 17:
                ufb ufbVar = (ufb) obj;
                ufbVar.d0 = f;
                ufbVar.f0 = f2;
                return;
            case 18:
                xac xacVar = (xac) obj;
                xacVar.L = f;
                xacVar.c();
                return;
            case 19:
                f2d f2dVar = (f2d) obj;
                f2dVar.e = f;
                f2dVar.setScaleX(f);
                f2dVar.setScaleY(f);
                return;
            case 20:
                a3d a3dVar = (a3d) obj;
                a3dVar.c0 = f;
                a3dVar.G0();
                return;
            default:
                ((z2d) obj).d.setConversionWobble(f);
                return;
        }
    }
}
