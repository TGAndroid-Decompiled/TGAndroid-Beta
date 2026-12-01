package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class s10 implements zt3 {
    public final byte a;
    public final Object b;

    public s10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(tua tuaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s20) obj).I1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                h31 h31Var = (h31) obj;
                h31Var.p = (int) f;
                h31Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((l21) obj).getWidth()) {
                    tuaVar.d();
                    return;
                }
                return;
            case 3:
                c52 c52Var = (c52) obj;
                c52Var.y0 = f;
                c52Var.A0();
                return;
            case 4:
                kn4 kn4Var = (kn4) obj;
                float f3 = f / 1000.0f;
                rt rtVar = kn4Var.a;
                rtVar.setPivotX(gl.M(28.0f));
                rtVar.setPivotY(gl.M(28.0f));
                rtVar.setScaleX(f3);
                rtVar.setScaleY(f3);
                rtVar.setAlpha(aze.a(f3, 0.0f, 1.0f));
                kn4Var.invalidate();
                return;
            case 5:
                z16 z16Var = (z16) obj;
                float f4 = f / 1000.0f;
                z16Var.t1 = f4;
                f08 f08Var = z16Var.l1;
                f08Var.setAlpha(f4);
                f08Var.invalidate();
                z16Var.T0.invalidate();
                z16Var.k1.getTypefaceCell().setAlpha(1.0f - z16Var.t1);
                return;
            case 6:
                lk6 lk6Var = ((yk6) obj).c0;
                if (lk6Var != null) {
                    int i2 = lk6.G;
                    View view = lk6Var.c;
                    ViewGroup viewGroup = lk6Var.b;
                    PointF pointF = lk6Var.E;
                    aoc.b(view, viewGroup, pointF);
                    yr4 yr4Var = lk6Var.h;
                    yr4Var.setTranslationX(pointF.x);
                    yr4Var.setTranslationY(pointF.y);
                    lk6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                eq7 eq7Var = (eq7) obj;
                boolean z = eq7Var.d;
                float f5 = eq7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    eq7Var.e = true;
                    eq7Var.c.d();
                    return;
                }
                eq7Var.a = f;
                eq7Var.f.M0();
                return;
            case 8:
                l18 l18Var = (l18) obj;
                float f6 = f / 1000.0f;
                l18Var.j1 = f6;
                f08 f08Var2 = l18Var.c1;
                f08Var2.setAlpha(f6);
                f08Var2.invalidate();
                l18Var.K0.invalidate();
                l18Var.b1.getTypefaceCell().setAlpha(1.0f - l18Var.j1);
                return;
            case 9:
                ((tk7) obj).x();
                return;
            case 10:
                g78 g78Var = (g78) obj;
                float f7 = f / 100.0f;
                g78Var.b = f7;
                TextView textView = g78Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                g78Var.invalidate();
                return;
            case 11:
                fh8 fh8Var = (fh8) obj;
                fh8Var.c0 = f;
                fh8Var.e0 = f2;
                fh8Var.G();
                return;
            case 12:
                wh8 wh8Var = (wh8) obj;
                if (wh8Var.e > wh8Var.f) {
                    i = gl.M(48.0f);
                } else {
                    i = 0;
                }
                wkc wkcVar = wh8Var.s.q3;
                int measuredHeight = wh8Var.getMeasuredHeight();
                wkcVar.h = (int) (((wh8Var.getMeasuredWidth() - gl.M(16.0f)) - f) - i);
                wkcVar.i = measuredHeight;
                View view2 = wkcVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                qj3 qj3Var = (qj3) obj;
                qj3Var.E = f / 1000.0f;
                qj3Var.invalidate();
                return;
            case 14:
                ((wv9) obj).k(f);
                return;
            case 15:
                y2a y2aVar = (y2a) obj;
                wkc wkcVar2 = y2aVar.r.P;
                int measuredHeight2 = y2aVar.getMeasuredHeight();
                wkcVar2.h = (int) (((y2aVar.getMeasuredWidth() - gl.M(16.0f)) - f) - 0.0f);
                wkcVar2.i = measuredHeight2;
                View view3 = wkcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                lja ljaVar = (lja) obj;
                float f8 = f / 1000.0f;
                dra draVar = ljaVar.c;
                draVar.setAlpha(f8);
                s59 s59Var = ljaVar.b;
                float f9 = 1.0f - f8;
                s59Var.setAlpha(f9);
                draVar.setTranslationX(f9 * (-gl.M(10.0f)));
                s59Var.setTranslationX(f8 * gl.M(10.0f));
                return;
            case 17:
                hcb hcbVar = (hcb) obj;
                hcbVar.d0 = f;
                hcbVar.f0 = f2;
                return;
            case 18:
                o7c o7cVar = (o7c) obj;
                o7cVar.L = f;
                o7cVar.c();
                return;
            case 19:
                tyc tycVar = (tyc) obj;
                tycVar.e = f;
                tycVar.setScaleX(f);
                tycVar.setScaleY(f);
                return;
            case 20:
                nzc nzcVar = (nzc) obj;
                nzcVar.c0 = f;
                nzcVar.F0();
                return;
            default:
                ((mzc) obj).d.setConversionWobble(f);
                return;
        }
    }
}
