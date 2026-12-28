package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class j30 implements fw3 {
    public final byte a;
    public final Object b;

    public j30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(xxa xxaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((j40) obj).L1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                n41 n41Var = (n41) obj;
                n41Var.p = (int) f;
                n41Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((s31) obj).getWidth()) {
                    xxaVar.d();
                    return;
                }
                return;
            case 3:
                m52 m52Var = (m52) obj;
                m52Var.B0 = f;
                m52Var.B0();
                return;
            case 4:
                cq4 cq4Var = (cq4) obj;
                float f3 = f / 1000.0f;
                u6a u6aVar = cq4Var.a;
                u6aVar.setPivotX(nm.M(28.0f));
                u6aVar.setPivotY(nm.M(28.0f));
                u6aVar.setScaleX(f3);
                u6aVar.setScaleY(f3);
                u6aVar.setAlpha(trh.a(f3, 0.0f, 1.0f));
                cq4Var.invalidate();
                return;
            case 5:
                t56 t56Var = (t56) obj;
                float f4 = f / 1000.0f;
                t56Var.i1 = f4;
                r48 r48Var = t56Var.Z0;
                r48Var.setAlpha(f4);
                r48Var.invalidate();
                t56Var.H0.invalidate();
                t56Var.Y0.getTypefaceCell().setAlpha(1.0f - t56Var.i1);
                return;
            case 6:
                eo6 eo6Var = ((po6) obj).f0;
                if (eo6Var != null) {
                    int i2 = eo6.J;
                    View view = eo6Var.c;
                    ViewGroup viewGroup = eo6Var.b;
                    PointF pointF = eo6Var.H;
                    wff.b(view, viewGroup, pointF);
                    qu4 qu4Var = eo6Var.h;
                    qu4Var.setTranslationX(pointF.x);
                    qu4Var.setTranslationY(pointF.y);
                    eo6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                pt7 pt7Var = (pt7) obj;
                boolean z = pt7Var.d;
                float f5 = pt7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    pt7Var.e = true;
                    pt7Var.c.d();
                    return;
                }
                pt7Var.a = f;
                pt7Var.g.D1();
                return;
            case 8:
                y58 y58Var = (y58) obj;
                float f6 = f / 1000.0f;
                y58Var.Z0 = f6;
                r48 r48Var2 = y58Var.Q0;
                r48Var2.setAlpha(f6);
                r48Var2.invalidate();
                y58Var.y0.invalidate();
                y58Var.P0.getTypefaceCell().setAlpha(1.0f - y58Var.Z0);
                return;
            case 9:
                ((wn7) obj).A();
                return;
            case 10:
                kb8 kb8Var = (kb8) obj;
                float f7 = f / 100.0f;
                kb8Var.b = f7;
                TextView textView = kb8Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                kb8Var.invalidate();
                return;
            case 11:
                dl8 dl8Var = (dl8) obj;
                dl8Var.f0 = f;
                dl8Var.h0 = f2;
                dl8Var.G();
                return;
            case 12:
                tl8 tl8Var = (tl8) obj;
                if (tl8Var.e > tl8Var.f) {
                    i = nm.M(48.0f);
                } else {
                    i = 0;
                }
                lcf lcfVar = tl8Var.s.t3;
                int measuredHeight = tl8Var.getMeasuredHeight();
                lcfVar.h = (int) (((tl8Var.getMeasuredWidth() - nm.M(16.0f)) - f) - i);
                lcfVar.i = measuredHeight;
                View view2 = lcfVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                tl3 tl3Var = (tl3) obj;
                tl3Var.H = f / 1000.0f;
                tl3Var.invalidate();
                return;
            case 14:
                ((jz9) obj).k(f);
                return;
            case 15:
                g6a g6aVar = (g6a) obj;
                lcf lcfVar2 = g6aVar.r.S;
                int measuredHeight2 = g6aVar.getMeasuredHeight();
                lcfVar2.h = (int) (((g6aVar.getMeasuredWidth() - nm.M(16.0f)) - f) - 0.0f);
                lcfVar2.i = measuredHeight2;
                View view3 = lcfVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                uma umaVar = (uma) obj;
                float f8 = f / 1000.0f;
                hua huaVar = umaVar.c;
                huaVar.setAlpha(f8);
                l77 l77Var = umaVar.b;
                float f9 = 1.0f - f8;
                l77Var.setAlpha(f9);
                huaVar.setTranslationX(f9 * (-nm.M(10.0f)));
                l77Var.setTranslationX(f8 * nm.M(10.0f));
                return;
            case 17:
                gfb gfbVar = (gfb) obj;
                gfbVar.g0 = f;
                gfbVar.i0 = f2;
                return;
            case 18:
                oxe oxeVar = (oxe) obj;
                oxeVar.O = f;
                oxeVar.c();
                return;
            case 19:
                uqf uqfVar = (uqf) obj;
                uqfVar.e = f;
                uqfVar.setScaleX(f);
                uqfVar.setScaleY(f);
                return;
            case 20:
                nrf nrfVar = (nrf) obj;
                nrfVar.f0 = f;
                nrfVar.O0();
                return;
            default:
                ((mrf) obj).d.setConversionWobble(f);
                return;
        }
    }
}
