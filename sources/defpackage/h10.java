package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class h10 implements at3 {
    public final byte a;
    public final Object b;

    public h10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(hsa hsaVar, float f, float f2) {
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
                    hsaVar.d();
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
                m42Var.l0();
                return;
            case 5:
                hm4 hm4Var = (hm4) obj;
                float f3 = f / 1000.0f;
                st stVar = hm4Var.a;
                stVar.setPivotX(gl.M(28.0f));
                stVar.setPivotY(gl.M(28.0f));
                stVar.setScaleX(f3);
                stVar.setScaleY(f3);
                stVar.setAlpha(bwe.a(f3, 0.0f, 1.0f));
                hm4Var.invalidate();
                return;
            case 6:
                yz5 yz5Var = (yz5) obj;
                float f4 = f / 1000.0f;
                yz5Var.n1 = f4;
                ux7 ux7Var = yz5Var.f1;
                ux7Var.setAlpha(f4);
                ux7Var.invalidate();
                yz5Var.N0.invalidate();
                yz5Var.e1.getTypefaceCell().setAlpha(1.0f - yz5Var.n1);
                return;
            case 7:
                ji6 ji6Var = ((vi6) obj).c0;
                if (ji6Var != null) {
                    int i2 = ji6.G;
                    View view = ji6Var.c;
                    ViewGroup viewGroup = ji6Var.b;
                    PointF pointF = ji6Var.E;
                    plc.b(view, viewGroup, pointF);
                    wq4 wq4Var = ji6Var.h;
                    wq4Var.setTranslationX(pointF.x);
                    wq4Var.setTranslationY(pointF.y);
                    ji6Var.requestLayout();
                    return;
                }
                return;
            case 8:
                xn7 xn7Var = (xn7) obj;
                boolean z = xn7Var.d;
                float f5 = xn7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    xn7Var.e = true;
                    xn7Var.c.d();
                    return;
                }
                xn7Var.a = f;
                xn7Var.f.D0();
                return;
            case 9:
                az7 az7Var = (az7) obj;
                float f6 = f / 1000.0f;
                az7Var.d1 = f6;
                ux7 ux7Var2 = az7Var.W0;
                ux7Var2.setAlpha(f6);
                ux7Var2.invalidate();
                az7Var.E0.invalidate();
                az7Var.V0.getTypefaceCell().setAlpha(1.0f - az7Var.d1);
                return;
            case 10:
                ((pi7) obj).x();
                return;
            case 11:
                v48 v48Var = (v48) obj;
                float f7 = f / 100.0f;
                v48Var.b = f7;
                TextView textView = v48Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                v48Var.invalidate();
                return;
            case 12:
                te8 te8Var = (te8) obj;
                te8Var.c0 = f;
                te8Var.e0 = f2;
                te8Var.G();
                return;
            case 13:
                kf8 kf8Var = (kf8) obj;
                if (kf8Var.e > kf8Var.f) {
                    i = gl.M(48.0f);
                } else {
                    i = 0;
                }
                jic jicVar = kf8Var.s.q3;
                int measuredHeight = kf8Var.getMeasuredHeight();
                jicVar.h = (int) (((kf8Var.getMeasuredWidth() - gl.M(16.0f)) - f) - i);
                jicVar.i = measuredHeight;
                View view2 = jicVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 14:
                ui3 ui3Var = (ui3) obj;
                ui3Var.E = f / 1000.0f;
                ui3Var.invalidate();
                return;
            case 15:
                ((nt9) obj).k(f);
                return;
            case 16:
                p0a p0aVar = (p0a) obj;
                jic jicVar2 = p0aVar.r.P;
                int measuredHeight2 = p0aVar.getMeasuredHeight();
                jicVar2.h = (int) (((p0aVar.getMeasuredWidth() - gl.M(16.0f)) - f) - 0.0f);
                jicVar2.i = measuredHeight2;
                View view3 = jicVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 17:
                aha ahaVar = (aha) obj;
                float f8 = f / 1000.0f;
                qoa qoaVar = ahaVar.c;
                qoaVar.setAlpha(f8);
                k39 k39Var = ahaVar.b;
                float f9 = 1.0f - f8;
                k39Var.setAlpha(f9);
                qoaVar.setTranslationX(f9 * (-gl.M(10.0f)));
                k39Var.setTranslationX(f8 * gl.M(10.0f));
                return;
            case 18:
                v9b v9bVar = (v9b) obj;
                v9bVar.d0 = f;
                v9bVar.f0 = f2;
                return;
            case 19:
                c5c c5cVar = (c5c) obj;
                c5cVar.H = f;
                c5cVar.c();
                return;
            case 20:
                ewc ewcVar = (ewc) obj;
                ewcVar.e = f;
                ewcVar.setScaleX(f);
                ewcVar.setScaleY(f);
                return;
            case 21:
                zwc zwcVar = (zwc) obj;
                zwcVar.c0 = f;
                zwcVar.F0();
                return;
            default:
                ((ywc) obj).d.setConversionWobble(f);
                return;
        }
    }
}
