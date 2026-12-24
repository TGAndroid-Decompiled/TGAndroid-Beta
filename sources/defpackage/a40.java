package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class a40 implements mz3 {
    public final byte a;
    public final Object b;

    public a40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(g9b g9bVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a50) obj).L1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                w51 w51Var = (w51) obj;
                w51Var.p = (int) f;
                w51Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((a51) obj).getWidth()) {
                    g9bVar.d();
                    return;
                }
                return;
            case 3:
                t72 t72Var = (t72) obj;
                t72Var.B0 = f;
                t72Var.B0();
                return;
            case 4:
                hu4 hu4Var = (hu4) obj;
                float f3 = f / 1000.0f;
                wga wgaVar = hu4Var.a;
                wgaVar.setPivotX(cn.M(28.0f));
                wgaVar.setPivotY(cn.M(28.0f));
                wgaVar.setScaleX(f3);
                wgaVar.setScaleY(f3);
                wgaVar.setAlpha(qhf.a(f3, 0.0f, 1.0f));
                hu4Var.invalidate();
                return;
            case 5:
                zb6 zb6Var = (zb6) obj;
                float f4 = f / 1000.0f;
                zb6Var.i1 = f4;
                pc8 pc8Var = zb6Var.Z0;
                pc8Var.setAlpha(f4);
                pc8Var.invalidate();
                zb6Var.H0.invalidate();
                zb6Var.Y0.getTypefaceCell().setAlpha(1.0f - zb6Var.i1);
                return;
            case 6:
                su6 su6Var = ((ev6) obj).f0;
                if (su6Var != null) {
                    int i2 = su6.J;
                    View view = su6Var.c;
                    ViewGroup viewGroup = su6Var.b;
                    PointF pointF = su6Var.H;
                    c6d.b(view, viewGroup, pointF);
                    wy4 wy4Var = su6Var.h;
                    wy4Var.setTranslationX(pointF.x);
                    wy4Var.setTranslationY(pointF.y);
                    su6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                z08 z08Var = (z08) obj;
                boolean z = z08Var.d;
                float f5 = z08Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    z08Var.e = true;
                    z08Var.c.d();
                    return;
                }
                z08Var.a = f;
                z08Var.g.D1();
                return;
            case 8:
                xd8 xd8Var = (xd8) obj;
                float f6 = f / 1000.0f;
                xd8Var.Z0 = f6;
                pc8 pc8Var2 = xd8Var.Q0;
                pc8Var2.setAlpha(f6);
                pc8Var2.invalidate();
                xd8Var.y0.invalidate();
                xd8Var.P0.getTypefaceCell().setAlpha(1.0f - xd8Var.Z0);
                return;
            case 9:
                ((dv7) obj).A();
                return;
            case 10:
                uj8 uj8Var = (uj8) obj;
                float f7 = f / 100.0f;
                uj8Var.b = f7;
                TextView textView = uj8Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                uj8Var.invalidate();
                return;
            case 11:
                rt8 rt8Var = (rt8) obj;
                rt8Var.f0 = f;
                rt8Var.h0 = f2;
                rt8Var.G();
                return;
            case 12:
                iu8 iu8Var = (iu8) obj;
                if (iu8Var.e > iu8Var.f) {
                    i = cn.M(48.0f);
                } else {
                    i = 0;
                }
                u2d u2dVar = iu8Var.s.t3;
                int measuredHeight = iu8Var.getMeasuredHeight();
                u2dVar.h = (int) (((iu8Var.getMeasuredWidth() - cn.M(16.0f)) - f) - i);
                u2dVar.i = measuredHeight;
                View view2 = u2dVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                yo3 yo3Var = (yo3) obj;
                yo3Var.H = f / 1000.0f;
                yo3Var.invalidate();
                return;
            case 14:
                ((e9a) obj).k(f);
                return;
            case 15:
                jga jgaVar = (jga) obj;
                u2d u2dVar2 = jgaVar.r.S;
                int measuredHeight2 = jgaVar.getMeasuredHeight();
                u2dVar2.h = (int) (((jgaVar.getMeasuredWidth() - cn.M(16.0f)) - f) - 0.0f);
                u2dVar2.i = measuredHeight2;
                View view3 = u2dVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                mxa mxaVar = (mxa) obj;
                float f8 = f / 1000.0f;
                p5b p5bVar = mxaVar.c;
                p5bVar.setAlpha(f8);
                wi9 wi9Var = mxaVar.b;
                float f9 = 1.0f - f8;
                wi9Var.setAlpha(f9);
                p5bVar.setTranslationX(f9 * (-cn.M(10.0f)));
                wi9Var.setTranslationX(f8 * cn.M(10.0f));
                return;
            case 17:
                xqb xqbVar = (xqb) obj;
                xqbVar.g0 = f;
                xqbVar.i0 = f2;
                return;
            case 18:
                inc incVar = (inc) obj;
                incVar.O = f;
                incVar.c();
                return;
            case 19:
                ygd ygdVar = (ygd) obj;
                ygdVar.e = f;
                ygdVar.setScaleX(f);
                ygdVar.setScaleY(f);
                return;
            case 20:
                thd thdVar = (thd) obj;
                thdVar.f0 = f;
                thdVar.O0();
                return;
            default:
                ((shd) obj).d.setConversionWobble(f);
                return;
        }
    }
}
