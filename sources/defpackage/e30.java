package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class e30 implements qu3 {
    public final byte a;
    public final Object b;

    public e30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(ata ataVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e40) obj).L1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                c41 c41Var = (c41) obj;
                c41Var.p = (int) f;
                c41Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((h31) obj).getWidth()) {
                    ataVar.d();
                    return;
                }
                return;
            case 3:
                j42 j42Var = (j42) obj;
                j42Var.B0 = f;
                j42Var.A0();
                return;
            case 4:
                rn4 rn4Var = (rn4) obj;
                float f3 = f / 1000.0f;
                o2a o2aVar = rn4Var.a;
                o2aVar.setPivotX(pm.M(28.0f));
                o2aVar.setPivotY(pm.M(28.0f));
                o2aVar.setScaleX(f3);
                o2aVar.setScaleY(f3);
                o2aVar.setAlpha(o3i.a(f3, 0.0f, 1.0f));
                rn4Var.invalidate();
                return;
            case 5:
                j26 j26Var = (j26) obj;
                float f4 = f / 1000.0f;
                j26Var.i1 = f4;
                a28 a28Var = j26Var.Z0;
                a28Var.setAlpha(f4);
                a28Var.invalidate();
                j26Var.H0.invalidate();
                j26Var.Y0.getTypefaceCell().setAlpha(1.0f - j26Var.i1);
                return;
            case 6:
                il6 il6Var = ((tl6) obj).f0;
                if (il6Var != null) {
                    int i2 = il6.J;
                    View view = il6Var.c;
                    ViewGroup viewGroup = il6Var.b;
                    PointF pointF = il6Var.H;
                    xrf.b(view, viewGroup, pointF);
                    ds4 ds4Var = il6Var.h;
                    ds4Var.setTranslationX(pointF.x);
                    ds4Var.setTranslationY(pointF.y);
                    il6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                oq7 oq7Var = (oq7) obj;
                boolean z = oq7Var.d;
                float f5 = oq7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    oq7Var.e = true;
                    oq7Var.c.d();
                    return;
                }
                oq7Var.a = f;
                oq7Var.g.D1();
                return;
            case 8:
                g38 g38Var = (g38) obj;
                float f6 = f / 1000.0f;
                g38Var.Z0 = f6;
                a28 a28Var2 = g38Var.Q0;
                a28Var2.setAlpha(f6);
                a28Var2.invalidate();
                g38Var.y0.invalidate();
                g38Var.P0.getTypefaceCell().setAlpha(1.0f - g38Var.Z0);
                return;
            case 9:
                ((vk7) obj).A();
                return;
            case 10:
                p88 p88Var = (p88) obj;
                float f7 = f / 100.0f;
                p88Var.b = f7;
                TextView textView = p88Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                p88Var.invalidate();
                return;
            case 11:
                ai8 ai8Var = (ai8) obj;
                ai8Var.f0 = f;
                ai8Var.h0 = f2;
                ai8Var.G();
                return;
            case 12:
                qi8 qi8Var = (qi8) obj;
                if (qi8Var.e > qi8Var.f) {
                    i = pm.M(48.0f);
                } else {
                    i = 0;
                }
                kof kofVar = qi8Var.s.t3;
                int measuredHeight = qi8Var.getMeasuredHeight();
                kofVar.h = (int) (((qi8Var.getMeasuredWidth() - pm.M(16.0f)) - f) - i);
                kofVar.i = measuredHeight;
                View view2 = kofVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                ek3 ek3Var = (ek3) obj;
                ek3Var.H = f / 1000.0f;
                ek3Var.invalidate();
                return;
            case 14:
                ((dv9) obj).k(f);
                return;
            case 15:
                b2a b2aVar = (b2a) obj;
                kof kofVar2 = b2aVar.r.S;
                int measuredHeight2 = b2aVar.getMeasuredHeight();
                kofVar2.h = (int) (((b2aVar.getMeasuredWidth() - pm.M(16.0f)) - f) - 0.0f);
                kofVar2.i = measuredHeight2;
                View view3 = kofVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                eia eiaVar = (eia) obj;
                float f8 = f / 1000.0f;
                kpa kpaVar = eiaVar.c;
                kpaVar.setAlpha(f8);
                s47 s47Var = eiaVar.b;
                float f9 = 1.0f - f8;
                s47Var.setAlpha(f9);
                kpaVar.setTranslationX(f9 * (-pm.M(10.0f)));
                s47Var.setTranslationX(f8 * pm.M(10.0f));
                return;
            case 17:
                v9b v9bVar = (v9b) obj;
                v9bVar.g0 = f;
                v9bVar.i0 = f2;
                return;
            case 18:
                b9f b9fVar = (b9f) obj;
                b9fVar.O = f;
                b9fVar.c();
                return;
            case 19:
                l2g l2gVar = (l2g) obj;
                l2gVar.e = f;
                l2gVar.setScaleX(f);
                l2gVar.setScaleY(f);
                return;
            case 20:
                e3g e3gVar = (e3g) obj;
                e3gVar.f0 = f;
                e3gVar.O0();
                return;
            default:
                ((d3g) obj).d.setConversionWobble(f);
                return;
        }
    }
}
