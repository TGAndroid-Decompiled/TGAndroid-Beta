package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class j30 implements gw3 {
    public final byte a;
    public final Object b;

    public j30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(sza szaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((j40) obj).L1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                o41 o41Var = (o41) obj;
                o41Var.p = (int) f;
                o41Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((t31) obj).getWidth()) {
                    szaVar.d();
                    return;
                }
                return;
            case 3:
                n52 n52Var = (n52) obj;
                n52Var.B0 = f;
                n52Var.B0();
                return;
            case 4:
                dq4 dq4Var = (dq4) obj;
                float f3 = f / 1000.0f;
                p8a p8aVar = dq4Var.a;
                p8aVar.setPivotX(nm.M(28.0f));
                p8aVar.setPivotY(nm.M(28.0f));
                p8aVar.setScaleX(f3);
                p8aVar.setScaleY(f3);
                p8aVar.setAlpha(mvh.a(f3, 0.0f, 1.0f));
                dq4Var.invalidate();
                return;
            case 5:
                u56 u56Var = (u56) obj;
                float f4 = f / 1000.0f;
                u56Var.i1 = f4;
                k68 k68Var = u56Var.Z0;
                k68Var.setAlpha(f4);
                k68Var.invalidate();
                u56Var.H0.invalidate();
                u56Var.Y0.getTypefaceCell().setAlpha(1.0f - u56Var.i1);
                return;
            case 6:
                zo6 zo6Var = ((kp6) obj).f0;
                if (zo6Var != null) {
                    int i2 = zo6.J;
                    View view = zo6Var.c;
                    ViewGroup viewGroup = zo6Var.b;
                    PointF pointF = zo6Var.H;
                    tjf.b(view, viewGroup, pointF);
                    ru4 ru4Var = zo6Var.h;
                    ru4Var.setTranslationX(pointF.x);
                    ru4Var.setTranslationY(pointF.y);
                    zo6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                uu7 uu7Var = (uu7) obj;
                boolean z = uu7Var.d;
                float f5 = uu7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    uu7Var.e = true;
                    uu7Var.c.d();
                    return;
                }
                uu7Var.a = f;
                uu7Var.g.D1();
                return;
            case 8:
                q78 q78Var = (q78) obj;
                float f6 = f / 1000.0f;
                q78Var.Z0 = f6;
                k68 k68Var2 = q78Var.Q0;
                k68Var2.setAlpha(f6);
                k68Var2.invalidate();
                q78Var.y0.invalidate();
                q78Var.P0.getTypefaceCell().setAlpha(1.0f - q78Var.Z0);
                return;
            case 9:
                ((bp7) obj).A();
                return;
            case 10:
                ed8 ed8Var = (ed8) obj;
                float f7 = f / 100.0f;
                ed8Var.b = f7;
                TextView textView = ed8Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                ed8Var.invalidate();
                return;
            case 11:
                vm8 vm8Var = (vm8) obj;
                vm8Var.f0 = f;
                vm8Var.h0 = f2;
                vm8Var.G();
                return;
            case 12:
                ln8 ln8Var = (ln8) obj;
                if (ln8Var.e > ln8Var.f) {
                    i = nm.M(48.0f);
                } else {
                    i = 0;
                }
                igf igfVar = ln8Var.s.t3;
                int measuredHeight = ln8Var.getMeasuredHeight();
                igfVar.h = (int) (((ln8Var.getMeasuredWidth() - nm.M(16.0f)) - f) - i);
                igfVar.i = measuredHeight;
                View view2 = igfVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                ul3 ul3Var = (ul3) obj;
                ul3Var.H = f / 1000.0f;
                ul3Var.invalidate();
                return;
            case 14:
                ((c1a) obj).k(f);
                return;
            case 15:
                b8a b8aVar = (b8a) obj;
                igf igfVar2 = b8aVar.r.S;
                int measuredHeight2 = b8aVar.getMeasuredHeight();
                igfVar2.h = (int) (((b8aVar.getMeasuredWidth() - nm.M(16.0f)) - f) - 0.0f);
                igfVar2.i = measuredHeight2;
                View view3 = igfVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                qoa qoaVar = (qoa) obj;
                float f8 = f / 1000.0f;
                bwa bwaVar = qoaVar.c;
                bwaVar.setAlpha(f8);
                r87 r87Var = qoaVar.b;
                float f9 = 1.0f - f8;
                r87Var.setAlpha(f9);
                bwaVar.setTranslationX(f9 * (-nm.M(10.0f)));
                r87Var.setTranslationX(f8 * nm.M(10.0f));
                return;
            case 17:
                zgb zgbVar = (zgb) obj;
                zgbVar.g0 = f;
                zgbVar.i0 = f2;
                return;
            case 18:
                r0f r0fVar = (r0f) obj;
                r0fVar.O = f;
                r0fVar.c();
                return;
            case 19:
                nuf nufVar = (nuf) obj;
                nufVar.e = f;
                nufVar.setScaleX(f);
                nufVar.setScaleY(f);
                return;
            case 20:
                gvf gvfVar = (gvf) obj;
                gvfVar.f0 = f;
                gvfVar.O0();
                return;
            default:
                ((fvf) obj).d.setConversionWobble(f);
                return;
        }
    }
}
