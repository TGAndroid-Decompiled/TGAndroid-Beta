package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class a40 implements kz3 {
    public final byte a;
    public final Object b;

    public a40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(h8b h8bVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a50) obj).L1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                u51 u51Var = (u51) obj;
                u51Var.p = (int) f;
                u51Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((y41) obj).getWidth()) {
                    h8bVar.d();
                    return;
                }
                return;
            case 3:
                r72 r72Var = (r72) obj;
                r72Var.B0 = f;
                r72Var.B0();
                return;
            case 4:
                fu4 fu4Var = (fu4) obj;
                float f3 = f / 1000.0f;
                xfa xfaVar = fu4Var.a;
                xfaVar.setPivotX(cn.M(28.0f));
                xfaVar.setPivotY(cn.M(28.0f));
                xfaVar.setScaleX(f3);
                xfaVar.setScaleY(f3);
                xfaVar.setAlpha(igf.a(f3, 0.0f, 1.0f));
                fu4Var.invalidate();
                return;
            case 5:
                wb6 wb6Var = (wb6) obj;
                float f4 = f / 1000.0f;
                wb6Var.i1 = f4;
                qb8 qb8Var = wb6Var.Z0;
                qb8Var.setAlpha(f4);
                qb8Var.invalidate();
                wb6Var.H0.invalidate();
                wb6Var.Y0.getTypefaceCell().setAlpha(1.0f - wb6Var.i1);
                return;
            case 6:
                pu6 pu6Var = ((bv6) obj).f0;
                if (pu6Var != null) {
                    int i2 = pu6.J;
                    View view = pu6Var.c;
                    ViewGroup viewGroup = pu6Var.b;
                    PointF pointF = pu6Var.H;
                    r4d.b(view, viewGroup, pointF);
                    uy4 uy4Var = pu6Var.h;
                    uy4Var.setTranslationX(pointF.x);
                    uy4Var.setTranslationY(pointF.y);
                    pu6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                l08 l08Var = (l08) obj;
                boolean z = l08Var.d;
                float f5 = l08Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    l08Var.e = true;
                    l08Var.c.d();
                    return;
                }
                l08Var.a = f;
                l08Var.g.D1();
                return;
            case 8:
                xc8 xc8Var = (xc8) obj;
                float f6 = f / 1000.0f;
                xc8Var.Z0 = f6;
                qb8 qb8Var2 = xc8Var.Q0;
                qb8Var2.setAlpha(f6);
                qb8Var2.invalidate();
                xc8Var.y0.invalidate();
                xc8Var.P0.getTypefaceCell().setAlpha(1.0f - xc8Var.Z0);
                return;
            case 9:
                ((pu7) obj).A();
                return;
            case 10:
                si8 si8Var = (si8) obj;
                float f7 = f / 100.0f;
                si8Var.b = f7;
                TextView textView = si8Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                si8Var.invalidate();
                return;
            case 11:
                rs8 rs8Var = (rs8) obj;
                rs8Var.f0 = f;
                rs8Var.h0 = f2;
                rs8Var.G();
                return;
            case 12:
                it8 it8Var = (it8) obj;
                if (it8Var.e > it8Var.f) {
                    i = cn.M(48.0f);
                } else {
                    i = 0;
                }
                i1d i1dVar = it8Var.s.t3;
                int measuredHeight = it8Var.getMeasuredHeight();
                i1dVar.h = (int) (((it8Var.getMeasuredWidth() - cn.M(16.0f)) - f) - i);
                i1dVar.i = measuredHeight;
                View view2 = i1dVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                wo3 wo3Var = (wo3) obj;
                wo3Var.H = f / 1000.0f;
                wo3Var.invalidate();
                return;
            case 14:
                ((e8a) obj).k(f);
                return;
            case 15:
                jfa jfaVar = (jfa) obj;
                i1d i1dVar2 = jfaVar.r.S;
                int measuredHeight2 = jfaVar.getMeasuredHeight();
                i1dVar2.h = (int) (((jfaVar.getMeasuredWidth() - cn.M(16.0f)) - f) - 0.0f);
                i1dVar2.i = measuredHeight2;
                View view3 = i1dVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                mwa mwaVar = (mwa) obj;
                float f8 = f / 1000.0f;
                q4b q4bVar = mwaVar.c;
                q4bVar.setAlpha(f8);
                wh9 wh9Var = mwaVar.b;
                float f9 = 1.0f - f8;
                wh9Var.setAlpha(f9);
                q4bVar.setTranslationX(f9 * (-cn.M(10.0f)));
                wh9Var.setTranslationX(f8 * cn.M(10.0f));
                return;
            case 17:
                ypb ypbVar = (ypb) obj;
                ypbVar.g0 = f;
                ypbVar.i0 = f2;
                return;
            case 18:
                amc amcVar = (amc) obj;
                amcVar.O = f;
                amcVar.c();
                return;
            case 19:
                rfd rfdVar = (rfd) obj;
                rfdVar.e = f;
                rfdVar.setScaleX(f);
                rfdVar.setScaleY(f);
                return;
            case 20:
                kgd kgdVar = (kgd) obj;
                kgdVar.f0 = f;
                kgdVar.O0();
                return;
            default:
                ((jgd) obj).d.setConversionWobble(f);
                return;
        }
    }
}
