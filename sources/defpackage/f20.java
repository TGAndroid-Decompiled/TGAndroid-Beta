package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class f20 implements su3 {
    public final byte a;
    public final Object b;

    public f20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f30) obj).I1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                t31 t31Var = (t31) obj;
                t31Var.p = (int) f;
                t31Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((x21) obj).getWidth()) {
                    nvaVar.d();
                    return;
                }
                return;
            case 3:
                p52 p52Var = (p52) obj;
                p52Var.y0 = f;
                p52Var.A0();
                return;
            case 4:
                eo4 eo4Var = (eo4) obj;
                float f3 = f / 1000.0f;
                eu euVar = eo4Var.a;
                euVar.setPivotX(ol.M(28.0f));
                euVar.setPivotY(ol.M(28.0f));
                euVar.setScaleX(f3);
                euVar.setScaleY(f3);
                euVar.setAlpha(zze.a(f3, 0.0f, 1.0f));
                eo4Var.invalidate();
                return;
            case 5:
                t26 t26Var = (t26) obj;
                float f4 = f / 1000.0f;
                t26Var.x1 = f4;
                w08 w08Var = t26Var.p1;
                w08Var.setAlpha(f4);
                w08Var.invalidate();
                t26Var.X0.invalidate();
                t26Var.o1.getTypefaceCell().setAlpha(1.0f - t26Var.x1);
                return;
            case 6:
                fl6 fl6Var = ((sl6) obj).c0;
                if (fl6Var != null) {
                    int i2 = fl6.G;
                    View view = fl6Var.c;
                    ViewGroup viewGroup = fl6Var.b;
                    PointF pointF = fl6Var.E;
                    zoc.b(view, viewGroup, pointF);
                    rs4 rs4Var = fl6Var.h;
                    rs4Var.setTranslationX(pointF.x);
                    rs4Var.setTranslationY(pointF.y);
                    fl6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                vq7 vq7Var = (vq7) obj;
                boolean z = vq7Var.d;
                float f5 = vq7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    vq7Var.e = true;
                    vq7Var.c.d();
                    return;
                }
                vq7Var.a = f;
                vq7Var.f.V0();
                return;
            case 8:
                c28 c28Var = (c28) obj;
                float f6 = f / 1000.0f;
                c28Var.n1 = f6;
                w08 w08Var2 = c28Var.g1;
                w08Var2.setAlpha(f6);
                w08Var2.invalidate();
                c28Var.O0.invalidate();
                c28Var.f1.getTypefaceCell().setAlpha(1.0f - c28Var.n1);
                return;
            case 9:
                ((nl7) obj).z();
                return;
            case 10:
                x78 x78Var = (x78) obj;
                float f7 = f / 100.0f;
                x78Var.b = f7;
                TextView textView = x78Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                x78Var.invalidate();
                return;
            case 11:
                wh8 wh8Var = (wh8) obj;
                wh8Var.c0 = f;
                wh8Var.e0 = f2;
                wh8Var.G();
                return;
            case 12:
                ni8 ni8Var = (ni8) obj;
                if (ni8Var.e > ni8Var.f) {
                    i = ol.M(48.0f);
                } else {
                    i = 0;
                }
                ulc ulcVar = ni8Var.s.q3;
                int measuredHeight = ni8Var.getMeasuredHeight();
                ulcVar.h = (int) (((ni8Var.getMeasuredWidth() - ol.M(16.0f)) - f) - i);
                ulcVar.i = measuredHeight;
                View view2 = ulcVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                jk3 jk3Var = (jk3) obj;
                jk3Var.E = f / 1000.0f;
                jk3Var.invalidate();
                return;
            case 14:
                ((nw9) obj).k(f);
                return;
            case 15:
                p3a p3aVar = (p3a) obj;
                ulc ulcVar2 = p3aVar.r.P;
                int measuredHeight2 = p3aVar.getMeasuredHeight();
                ulcVar2.h = (int) (((p3aVar.getMeasuredWidth() - ol.M(16.0f)) - f) - 0.0f);
                ulcVar2.i = measuredHeight2;
                View view3 = ulcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                cka ckaVar = (cka) obj;
                float f8 = f / 1000.0f;
                ura uraVar = ckaVar.c;
                uraVar.setAlpha(f8);
                m69 m69Var = ckaVar.b;
                float f9 = 1.0f - f8;
                m69Var.setAlpha(f9);
                uraVar.setTranslationX(f9 * (-ol.M(10.0f)));
                m69Var.setTranslationX(f8 * ol.M(10.0f));
                return;
            case 17:
                bdb bdbVar = (bdb) obj;
                bdbVar.d0 = f;
                bdbVar.f0 = f2;
                return;
            case 18:
                j8c j8cVar = (j8c) obj;
                j8cVar.L = f;
                j8cVar.c();
                return;
            case 19:
                pzc pzcVar = (pzc) obj;
                pzcVar.e = f;
                pzcVar.setScaleX(f);
                pzcVar.setScaleY(f);
                return;
            case 20:
                k0d k0dVar = (k0d) obj;
                k0dVar.c0 = f;
                k0dVar.G0();
                return;
            default:
                ((j0d) obj).d.setConversionWobble(f);
                return;
        }
    }
}
