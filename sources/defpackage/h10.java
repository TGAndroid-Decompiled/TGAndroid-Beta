package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class h10 implements et3 {
    public final byte a;
    public final Object b;

    public h10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(pta ptaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((i20) obj).M1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                w21 w21Var = (w21) obj;
                w21Var.p = (int) f;
                w21Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((a21) obj).getWidth()) {
                    ptaVar.d();
                    return;
                }
                return;
            case 3:
                s12 s12Var = (s12) ((a12) obj).d;
                k12 k12Var = s12Var.w2;
                if (k12Var == s12Var.g2 || k12Var == s12Var.h2 || (s12Var.z1 && s12Var.q3 != null)) {
                    s12Var.L1(1);
                }
                s12Var.w2.m(s12Var.i4);
                s12Var.X0.g();
                s12Var.b.invalidate();
                return;
            case 4:
                m42 m42Var = (m42) obj;
                m42Var.n0 = f;
                m42Var.m0();
                return;
            case 5:
                mm4 mm4Var = (mm4) obj;
                float f3 = f / 1000.0f;
                st stVar = mm4Var.a;
                stVar.setPivotX(hl.M(28.0f));
                stVar.setPivotY(hl.M(28.0f));
                stVar.setScaleX(f3);
                stVar.setScaleY(f3);
                stVar.setAlpha(xxe.a(f3, 0.0f, 1.0f));
                mm4Var.invalidate();
                return;
            case 6:
                b16 b16Var = (b16) obj;
                float f4 = f / 1000.0f;
                b16Var.t1 = f4;
                bz7 bz7Var = b16Var.l1;
                bz7Var.setAlpha(f4);
                bz7Var.invalidate();
                b16Var.T0.invalidate();
                b16Var.k1.getTypefaceCell().setAlpha(1.0f - b16Var.t1);
                return;
            case 7:
                oj6 oj6Var = ((ak6) obj).c0;
                if (oj6Var != null) {
                    int i2 = oj6.G;
                    View view = oj6Var.c;
                    ViewGroup viewGroup = oj6Var.b;
                    PointF pointF = oj6Var.E;
                    xmc.b(view, viewGroup, pointF);
                    br4 br4Var = oj6Var.h;
                    br4Var.setTranslationX(pointF.x);
                    br4Var.setTranslationY(pointF.y);
                    oj6Var.requestLayout();
                    return;
                }
                return;
            case 8:
                cp7 cp7Var = (cp7) obj;
                boolean z = cp7Var.d;
                float f5 = cp7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    cp7Var.e = true;
                    cp7Var.c.d();
                    return;
                }
                cp7Var.a = f;
                cp7Var.f.K0();
                return;
            case 9:
                h08 h08Var = (h08) obj;
                float f6 = f / 1000.0f;
                h08Var.j1 = f6;
                bz7 bz7Var2 = h08Var.c1;
                bz7Var2.setAlpha(f6);
                bz7Var2.invalidate();
                h08Var.K0.invalidate();
                h08Var.b1.getTypefaceCell().setAlpha(1.0f - h08Var.j1);
                return;
            case 10:
                ((sj7) obj).x();
                return;
            case 11:
                d68 d68Var = (d68) obj;
                float f7 = f / 100.0f;
                d68Var.b = f7;
                TextView textView = d68Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                d68Var.invalidate();
                return;
            case 12:
                bg8 bg8Var = (bg8) obj;
                bg8Var.c0 = f;
                bg8Var.e0 = f2;
                bg8Var.G();
                return;
            case 13:
                sg8 sg8Var = (sg8) obj;
                if (sg8Var.e > sg8Var.f) {
                    i = hl.M(48.0f);
                } else {
                    i = 0;
                }
                rjc rjcVar = sg8Var.s.q3;
                int measuredHeight = sg8Var.getMeasuredHeight();
                rjcVar.h = (int) (((sg8Var.getMeasuredWidth() - hl.M(16.0f)) - f) - i);
                rjcVar.i = measuredHeight;
                View view2 = rjcVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 14:
                xi3 xi3Var = (xi3) obj;
                xi3Var.E = f / 1000.0f;
                xi3Var.invalidate();
                return;
            case 15:
                ((uu9) obj).k(f);
                return;
            case 16:
                w1a w1aVar = (w1a) obj;
                rjc rjcVar2 = w1aVar.r.P;
                int measuredHeight2 = w1aVar.getMeasuredHeight();
                rjcVar2.h = (int) (((w1aVar.getMeasuredWidth() - hl.M(16.0f)) - f) - 0.0f);
                rjcVar2.i = measuredHeight2;
                View view3 = rjcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 17:
                gia giaVar = (gia) obj;
                float f8 = f / 1000.0f;
                xpa xpaVar = giaVar.c;
                xpaVar.setAlpha(f8);
                q49 q49Var = giaVar.b;
                float f9 = 1.0f - f8;
                q49Var.setAlpha(f9);
                xpaVar.setTranslationX(f9 * (-hl.M(10.0f)));
                q49Var.setTranslationX(f8 * hl.M(10.0f));
                return;
            case 18:
                cbb cbbVar = (cbb) obj;
                cbbVar.d0 = f;
                cbbVar.f0 = f2;
                return;
            case 19:
                j6c j6cVar = (j6c) obj;
                j6cVar.L = f;
                j6cVar.c();
                return;
            case 20:
                pxc pxcVar = (pxc) obj;
                pxcVar.e = f;
                pxcVar.setScaleX(f);
                pxcVar.setScaleY(f);
                return;
            case 21:
                kyc kycVar = (kyc) obj;
                kycVar.c0 = f;
                kycVar.F0();
                return;
            default:
                ((jyc) obj).d.setConversionWobble(f);
                return;
        }
    }
}
