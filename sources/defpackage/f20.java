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
    public final void a(mva mvaVar, float f, float f2) {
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
                    mvaVar.d();
                    return;
                }
                return;
            case 3:
                p52 p52Var = (p52) obj;
                p52Var.y0 = f;
                p52Var.A0();
                return;
            case 4:
                do4 do4Var = (do4) obj;
                float f3 = f / 1000.0f;
                eu euVar = do4Var.a;
                euVar.setPivotX(ol.M(28.0f));
                euVar.setPivotY(ol.M(28.0f));
                euVar.setScaleX(f3);
                euVar.setScaleY(f3);
                euVar.setAlpha(yze.a(f3, 0.0f, 1.0f));
                do4Var.invalidate();
                return;
            case 5:
                s26 s26Var = (s26) obj;
                float f4 = f / 1000.0f;
                s26Var.x1 = f4;
                v08 v08Var = s26Var.p1;
                v08Var.setAlpha(f4);
                v08Var.invalidate();
                s26Var.X0.invalidate();
                s26Var.o1.getTypefaceCell().setAlpha(1.0f - s26Var.x1);
                return;
            case 6:
                el6 el6Var = ((rl6) obj).c0;
                if (el6Var != null) {
                    int i2 = el6.G;
                    View view = el6Var.c;
                    ViewGroup viewGroup = el6Var.b;
                    PointF pointF = el6Var.E;
                    yoc.b(view, viewGroup, pointF);
                    qs4 qs4Var = el6Var.h;
                    qs4Var.setTranslationX(pointF.x);
                    qs4Var.setTranslationY(pointF.y);
                    el6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                uq7 uq7Var = (uq7) obj;
                boolean z = uq7Var.d;
                float f5 = uq7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    uq7Var.e = true;
                    uq7Var.c.d();
                    return;
                }
                uq7Var.a = f;
                uq7Var.f.V0();
                return;
            case 8:
                b28 b28Var = (b28) obj;
                float f6 = f / 1000.0f;
                b28Var.n1 = f6;
                v08 v08Var2 = b28Var.g1;
                v08Var2.setAlpha(f6);
                v08Var2.invalidate();
                b28Var.O0.invalidate();
                b28Var.f1.getTypefaceCell().setAlpha(1.0f - b28Var.n1);
                return;
            case 9:
                ((ml7) obj).z();
                return;
            case 10:
                w78 w78Var = (w78) obj;
                float f7 = f / 100.0f;
                w78Var.b = f7;
                TextView textView = w78Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                w78Var.invalidate();
                return;
            case 11:
                vh8 vh8Var = (vh8) obj;
                vh8Var.c0 = f;
                vh8Var.e0 = f2;
                vh8Var.G();
                return;
            case 12:
                mi8 mi8Var = (mi8) obj;
                if (mi8Var.e > mi8Var.f) {
                    i = ol.M(48.0f);
                } else {
                    i = 0;
                }
                tlc tlcVar = mi8Var.s.q3;
                int measuredHeight = mi8Var.getMeasuredHeight();
                tlcVar.h = (int) (((mi8Var.getMeasuredWidth() - ol.M(16.0f)) - f) - i);
                tlcVar.i = measuredHeight;
                View view2 = tlcVar.v;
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
                ((mw9) obj).k(f);
                return;
            case 15:
                o3a o3aVar = (o3a) obj;
                tlc tlcVar2 = o3aVar.r.P;
                int measuredHeight2 = o3aVar.getMeasuredHeight();
                tlcVar2.h = (int) (((o3aVar.getMeasuredWidth() - ol.M(16.0f)) - f) - 0.0f);
                tlcVar2.i = measuredHeight2;
                View view3 = tlcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                bka bkaVar = (bka) obj;
                float f8 = f / 1000.0f;
                tra traVar = bkaVar.c;
                traVar.setAlpha(f8);
                l69 l69Var = bkaVar.b;
                float f9 = 1.0f - f8;
                l69Var.setAlpha(f9);
                traVar.setTranslationX(f9 * (-ol.M(10.0f)));
                l69Var.setTranslationX(f8 * ol.M(10.0f));
                return;
            case 17:
                adb adbVar = (adb) obj;
                adbVar.d0 = f;
                adbVar.f0 = f2;
                return;
            case 18:
                i8c i8cVar = (i8c) obj;
                i8cVar.L = f;
                i8cVar.c();
                return;
            case 19:
                ozc ozcVar = (ozc) obj;
                ozcVar.e = f;
                ozcVar.setScaleX(f);
                ozcVar.setScaleY(f);
                return;
            case 20:
                j0d j0dVar = (j0d) obj;
                j0dVar.c0 = f;
                j0dVar.G0();
                return;
            default:
                ((i0d) obj).d.setConversionWobble(f);
                return;
        }
    }
}
