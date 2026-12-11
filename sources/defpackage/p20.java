package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class p20 implements av3 {
    public final byte a;
    public final Object b;

    public p20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(zxa zxaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p30) obj).I1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                e41 e41Var = (e41) obj;
                e41Var.p = (int) f;
                e41Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((i31) obj).getWidth()) {
                    zxaVar.d();
                    return;
                }
                return;
            case 3:
                u52 u52Var = (u52) obj;
                u52Var.y0 = f;
                u52Var.A0();
                return;
            case 4:
                so4 so4Var = (so4) obj;
                float f3 = f / 1000.0f;
                f6a f6aVar = so4Var.a;
                f6aVar.setPivotX(am.M(28.0f));
                f6aVar.setPivotY(am.M(28.0f));
                f6aVar.setScaleX(f3);
                f6aVar.setScaleY(f3);
                f6aVar.setAlpha(i2f.a(f3, 0.0f, 1.0f));
                so4Var.invalidate();
                return;
            case 5:
                l46 l46Var = (l46) obj;
                float f4 = f / 1000.0f;
                l46Var.d1 = f4;
                e38 e38Var = l46Var.V0;
                e38Var.setAlpha(f4);
                e38Var.invalidate();
                l46Var.D0.invalidate();
                l46Var.U0.getTypefaceCell().setAlpha(1.0f - l46Var.d1);
                return;
            case 6:
                bn6 bn6Var = ((nn6) obj).c0;
                if (bn6Var != null) {
                    int i2 = bn6.G;
                    View view = bn6Var.c;
                    ViewGroup viewGroup = bn6Var.b;
                    PointF pointF = bn6Var.E;
                    frc.b(view, viewGroup, pointF);
                    gt4 gt4Var = bn6Var.h;
                    gt4Var.setTranslationX(pointF.x);
                    gt4Var.setTranslationY(pointF.y);
                    bn6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                js7 js7Var = (js7) obj;
                boolean z = js7Var.d;
                float f5 = js7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    js7Var.e = true;
                    js7Var.c.d();
                    return;
                }
                js7Var.a = f;
                js7Var.g.z1();
                return;
            case 8:
                m48 m48Var = (m48) obj;
                float f6 = f / 1000.0f;
                m48Var.T0 = f6;
                e38 e38Var2 = m48Var.M0;
                e38Var2.setAlpha(f6);
                e38Var2.invalidate();
                m48Var.u0.invalidate();
                m48Var.L0.getTypefaceCell().setAlpha(1.0f - m48Var.T0);
                return;
            case 9:
                ((xm7) obj).z();
                return;
            case 10:
                ia8 ia8Var = (ia8) obj;
                float f7 = f / 100.0f;
                ia8Var.b = f7;
                TextView textView = ia8Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                ia8Var.invalidate();
                return;
            case 11:
                ik8 ik8Var = (ik8) obj;
                ik8Var.c0 = f;
                ik8Var.e0 = f2;
                ik8Var.G();
                return;
            case 12:
                al8 al8Var = (al8) obj;
                if (al8Var.e > al8Var.f) {
                    i = am.M(48.0f);
                } else {
                    i = 0;
                }
                boc bocVar = al8Var.s.q3;
                int measuredHeight = al8Var.getMeasuredHeight();
                bocVar.h = (int) (((al8Var.getMeasuredWidth() - am.M(16.0f)) - f) - i);
                bocVar.i = measuredHeight;
                View view2 = bocVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                sk3 sk3Var = (sk3) obj;
                sk3Var.E = f / 1000.0f;
                sk3Var.invalidate();
                return;
            case 14:
                ((ty9) obj).k(f);
                return;
            case 15:
                t5a t5aVar = (t5a) obj;
                boc bocVar2 = t5aVar.r.P;
                int measuredHeight2 = t5aVar.getMeasuredHeight();
                bocVar2.h = (int) (((t5aVar.getMeasuredWidth() - am.M(16.0f)) - f) - 0.0f);
                bocVar2.i = measuredHeight2;
                View view3 = bocVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                jma jmaVar = (jma) obj;
                float f8 = f / 1000.0f;
                kua kuaVar = jmaVar.c;
                kuaVar.setAlpha(f8);
                a99 a99Var = jmaVar.b;
                float f9 = 1.0f - f8;
                a99Var.setAlpha(f9);
                kuaVar.setTranslationX(f9 * (-am.M(10.0f)));
                a99Var.setTranslationX(f8 * am.M(10.0f));
                return;
            case 17:
                pfb pfbVar = (pfb) obj;
                pfbVar.d0 = f;
                pfbVar.f0 = f2;
                return;
            case 18:
                rac racVar = (rac) obj;
                racVar.L = f;
                racVar.c();
                return;
            case 19:
                v1d v1dVar = (v1d) obj;
                v1dVar.e = f;
                v1dVar.setScaleX(f);
                v1dVar.setScaleY(f);
                return;
            case 20:
                p2d p2dVar = (p2d) obj;
                p2dVar.c0 = f;
                p2dVar.H0();
                return;
            default:
                ((o2d) obj).d.setConversionWobble(f);
                return;
        }
    }
}
