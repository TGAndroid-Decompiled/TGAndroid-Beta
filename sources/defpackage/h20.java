package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class h20 implements zt3 {
    public final byte a;
    public final Object b;

    public h20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(qsa qsaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((i30) obj).M1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                v31 v31Var = (v31) obj;
                v31Var.p = (int) f;
                v31Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((z21) obj).getWidth()) {
                    qsaVar.d();
                    return;
                }
                return;
            case 3:
                o22 o22Var = (o22) ((w12) obj).d;
                g22 g22Var = o22Var.w2;
                if (g22Var == o22Var.g2 || g22Var == o22Var.h2 || (o22Var.z1 && o22Var.q3 != null)) {
                    o22Var.L1(1);
                }
                o22Var.w2.m(o22Var.i4);
                o22Var.X0.g();
                o22Var.b.invalidate();
                return;
            case 4:
                i52 i52Var = (i52) obj;
                i52Var.n0 = f;
                i52Var.m0();
                return;
            case 5:
                pm4 pm4Var = (pm4) obj;
                float f3 = f / 1000.0f;
                su suVar = pm4Var.a;
                suVar.setPivotX(hm.L(28.0f));
                suVar.setPivotY(hm.L(28.0f));
                suVar.setScaleX(f3);
                suVar.setScaleY(f3);
                suVar.setAlpha(owe.a(f3, 0.0f, 1.0f));
                pm4Var.invalidate();
                return;
            case 6:
                t06 t06Var = (t06) obj;
                float f4 = f / 1000.0f;
                t06Var.t1 = f4;
                fy7 fy7Var = t06Var.l1;
                fy7Var.setAlpha(f4);
                fy7Var.invalidate();
                t06Var.T0.invalidate();
                t06Var.k1.getTypefaceCell().setAlpha(1.0f - t06Var.t1);
                return;
            case 7:
                gj6 gj6Var = ((rj6) obj).c0;
                if (gj6Var != null) {
                    int i2 = gj6.G;
                    View view = gj6Var.c;
                    ViewGroup viewGroup = gj6Var.b;
                    PointF pointF = gj6Var.E;
                    amc.b(view, viewGroup, pointF);
                    br4 br4Var = gj6Var.h;
                    br4Var.setTranslationX(pointF.x);
                    br4Var.setTranslationY(pointF.y);
                    gj6Var.requestLayout();
                    return;
                }
                return;
            case 8:
                po7 po7Var = (po7) obj;
                po7Var.a = f;
                po7Var.d.y0();
                return;
            case 9:
                mz7 mz7Var = (mz7) obj;
                float f5 = f / 1000.0f;
                mz7Var.j1 = f5;
                fy7 fy7Var2 = mz7Var.c1;
                fy7Var2.setAlpha(f5);
                fy7Var2.invalidate();
                mz7Var.K0.invalidate();
                mz7Var.b1.getTypefaceCell().setAlpha(1.0f - mz7Var.j1);
                return;
            case 10:
                ((lj7) obj).x();
                return;
            case 11:
                f58 f58Var = (f58) obj;
                float f6 = f / 100.0f;
                f58Var.b = f6;
                TextView textView = f58Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f6 * 0.2f) + 0.8f);
                }
                f58Var.invalidate();
                return;
            case 12:
                df8 df8Var = (df8) obj;
                df8Var.c0 = f;
                df8Var.e0 = f2;
                df8Var.G();
                return;
            case 13:
                uf8 uf8Var = (uf8) obj;
                if (uf8Var.e > uf8Var.f) {
                    i = hm.L(48.0f);
                } else {
                    i = 0;
                }
                uic uicVar = uf8Var.s.q3;
                int measuredHeight = uf8Var.getMeasuredHeight();
                uicVar.h = (int) (((uf8Var.getMeasuredWidth() - hm.L(16.0f)) - f) - i);
                uicVar.i = measuredHeight;
                View view2 = uicVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 14:
                sj3 sj3Var = (sj3) obj;
                sj3Var.E = f / 1000.0f;
                sj3Var.invalidate();
                return;
            case 15:
                ((vt9) obj).k(f);
                return;
            case 16:
                x0a x0aVar = (x0a) obj;
                uic uicVar2 = x0aVar.r.P;
                int measuredHeight2 = x0aVar.getMeasuredHeight();
                uicVar2.h = (int) (((x0aVar.getMeasuredWidth() - hm.L(16.0f)) - f) - 0.0f);
                uicVar2.i = measuredHeight2;
                View view3 = uicVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 17:
                hha hhaVar = (hha) obj;
                float f7 = f / 1000.0f;
                yoa yoaVar = hhaVar.c;
                yoaVar.setAlpha(f7);
                r39 r39Var = hhaVar.b;
                float f8 = 1.0f - f7;
                r39Var.setAlpha(f8);
                yoaVar.setTranslationX(f8 * (-hm.L(10.0f)));
                r39Var.setTranslationX(f7 * hm.L(10.0f));
                return;
            case 18:
                eab eabVar = (eab) obj;
                eabVar.d0 = f;
                eabVar.f0 = f2;
                return;
            case 19:
                m5c m5cVar = (m5c) obj;
                m5cVar.H = f;
                m5cVar.c();
                return;
            case 20:
                owc owcVar = (owc) obj;
                owcVar.e = f;
                owcVar.setScaleX(f);
                owcVar.setScaleY(f);
                return;
            case 21:
                jxc jxcVar = (jxc) obj;
                jxcVar.c0 = f;
                jxcVar.G0();
                return;
            default:
                ((ixc) obj).d.setConversionWobble(f);
                return;
        }
    }
}
