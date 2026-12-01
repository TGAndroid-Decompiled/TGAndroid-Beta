package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class s10 implements yt3 {
    public final byte a;
    public final Object b;

    public s10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(qua quaVar, float f, float f2) {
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
                    quaVar.d();
                    return;
                }
                return;
            case 3:
                c52 c52Var = (c52) obj;
                c52Var.y0 = f;
                c52Var.A0();
                return;
            case 4:
                jn4 jn4Var = (jn4) obj;
                float f3 = f / 1000.0f;
                rt rtVar = jn4Var.a;
                rtVar.setPivotX(gl.M(28.0f));
                rtVar.setPivotY(gl.M(28.0f));
                rtVar.setScaleX(f3);
                rtVar.setScaleY(f3);
                rtVar.setAlpha(xye.a(f3, 0.0f, 1.0f));
                jn4Var.invalidate();
                return;
            case 5:
                y16 y16Var = (y16) obj;
                float f4 = f / 1000.0f;
                y16Var.t1 = f4;
                c08 c08Var = y16Var.l1;
                c08Var.setAlpha(f4);
                c08Var.invalidate();
                y16Var.T0.invalidate();
                y16Var.k1.getTypefaceCell().setAlpha(1.0f - y16Var.t1);
                return;
            case 6:
                kk6 kk6Var = ((xk6) obj).c0;
                if (kk6Var != null) {
                    int i2 = kk6.G;
                    View view = kk6Var.c;
                    ViewGroup viewGroup = kk6Var.b;
                    PointF pointF = kk6Var.E;
                    xnc.b(view, viewGroup, pointF);
                    xr4 xr4Var = kk6Var.h;
                    xr4Var.setTranslationX(pointF.x);
                    xr4Var.setTranslationY(pointF.y);
                    kk6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                bq7 bq7Var = (bq7) obj;
                boolean z = bq7Var.d;
                float f5 = bq7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    bq7Var.e = true;
                    bq7Var.c.d();
                    return;
                }
                bq7Var.a = f;
                bq7Var.f.K0();
                return;
            case 8:
                i18 i18Var = (i18) obj;
                float f6 = f / 1000.0f;
                i18Var.j1 = f6;
                c08 c08Var2 = i18Var.c1;
                c08Var2.setAlpha(f6);
                c08Var2.invalidate();
                i18Var.K0.invalidate();
                i18Var.b1.getTypefaceCell().setAlpha(1.0f - i18Var.j1);
                return;
            case 9:
                ((sk7) obj).x();
                return;
            case 10:
                d78 d78Var = (d78) obj;
                float f7 = f / 100.0f;
                d78Var.b = f7;
                TextView textView = d78Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                d78Var.invalidate();
                return;
            case 11:
                ch8 ch8Var = (ch8) obj;
                ch8Var.c0 = f;
                ch8Var.e0 = f2;
                ch8Var.G();
                return;
            case 12:
                th8 th8Var = (th8) obj;
                if (th8Var.e > th8Var.f) {
                    i = gl.M(48.0f);
                } else {
                    i = 0;
                }
                tkc tkcVar = th8Var.s.q3;
                int measuredHeight = th8Var.getMeasuredHeight();
                tkcVar.h = (int) (((th8Var.getMeasuredWidth() - gl.M(16.0f)) - f) - i);
                tkcVar.i = measuredHeight;
                View view2 = tkcVar.v;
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
                ((tv9) obj).k(f);
                return;
            case 15:
                v2a v2aVar = (v2a) obj;
                tkc tkcVar2 = v2aVar.r.P;
                int measuredHeight2 = v2aVar.getMeasuredHeight();
                tkcVar2.h = (int) (((v2aVar.getMeasuredWidth() - gl.M(16.0f)) - f) - 0.0f);
                tkcVar2.i = measuredHeight2;
                View view3 = tkcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                ija ijaVar = (ija) obj;
                float f8 = f / 1000.0f;
                ara araVar = ijaVar.c;
                araVar.setAlpha(f8);
                p59 p59Var = ijaVar.b;
                float f9 = 1.0f - f8;
                p59Var.setAlpha(f9);
                araVar.setTranslationX(f9 * (-gl.M(10.0f)));
                p59Var.setTranslationX(f8 * gl.M(10.0f));
                return;
            case 17:
                ecb ecbVar = (ecb) obj;
                ecbVar.d0 = f;
                ecbVar.f0 = f2;
                return;
            case 18:
                l7c l7cVar = (l7c) obj;
                l7cVar.L = f;
                l7cVar.c();
                return;
            case 19:
                qyc qycVar = (qyc) obj;
                qycVar.e = f;
                qycVar.setScaleX(f);
                qycVar.setScaleY(f);
                return;
            case 20:
                kzc kzcVar = (kzc) obj;
                kzcVar.c0 = f;
                kzcVar.F0();
                return;
            default:
                ((jzc) obj).d.setConversionWobble(f);
                return;
        }
    }
}
