package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class g20 implements uu3 {
    public final byte a;
    public final Object b;

    public g20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(axa axaVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((g30) obj).I1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                u31 u31Var = (u31) obj;
                u31Var.p = (int) f;
                u31Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((y21) obj).getWidth()) {
                    axaVar.d();
                    return;
                }
                return;
            case 3:
                p52 p52Var = (p52) obj;
                p52Var.y0 = f;
                p52Var.A0();
                return;
            case 4:
                no4 no4Var = (no4) obj;
                float f3 = f / 1000.0f;
                fu fuVar = no4Var.a;
                fuVar.setPivotX(pl.M(28.0f));
                fuVar.setPivotY(pl.M(28.0f));
                fuVar.setScaleX(f3);
                fuVar.setScaleY(f3);
                fuVar.setAlpha(p1f.a(f3, 0.0f, 1.0f));
                no4Var.invalidate();
                return;
            case 5:
                d36 d36Var = (d36) obj;
                float f4 = f / 1000.0f;
                d36Var.x1 = f4;
                d28 d28Var = d36Var.p1;
                d28Var.setAlpha(f4);
                d28Var.invalidate();
                d36Var.X0.invalidate();
                d36Var.o1.getTypefaceCell().setAlpha(1.0f - d36Var.x1);
                return;
            case 6:
                rl6 rl6Var = ((dm6) obj).c0;
                if (rl6Var != null) {
                    int i2 = rl6.G;
                    View view = rl6Var.c;
                    ViewGroup viewGroup = rl6Var.b;
                    PointF pointF = rl6Var.E;
                    pqc.b(view, viewGroup, pointF);
                    at4 at4Var = rl6Var.h;
                    at4Var.setTranslationX(pointF.x);
                    at4Var.setTranslationY(pointF.y);
                    rl6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                ir7 ir7Var = (ir7) obj;
                boolean z = ir7Var.d;
                float f5 = ir7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    ir7Var.e = true;
                    ir7Var.c.d();
                    return;
                }
                ir7Var.a = f;
                ir7Var.g.r1();
                return;
            case 8:
                j38 j38Var = (j38) obj;
                float f6 = f / 1000.0f;
                j38Var.n1 = f6;
                d28 d28Var2 = j38Var.g1;
                d28Var2.setAlpha(f6);
                d28Var2.invalidate();
                j38Var.O0.invalidate();
                j38Var.f1.getTypefaceCell().setAlpha(1.0f - j38Var.n1);
                return;
            case 9:
                ((yl7) obj).z();
                return;
            case 10:
                f98 f98Var = (f98) obj;
                float f7 = f / 100.0f;
                f98Var.b = f7;
                TextView textView = f98Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                f98Var.invalidate();
                return;
            case 11:
                dj8 dj8Var = (dj8) obj;
                dj8Var.c0 = f;
                dj8Var.e0 = f2;
                dj8Var.G();
                return;
            case 12:
                uj8 uj8Var = (uj8) obj;
                if (uj8Var.e > uj8Var.f) {
                    i = pl.M(48.0f);
                } else {
                    i = 0;
                }
                jnc jncVar = uj8Var.s.q3;
                int measuredHeight = uj8Var.getMeasuredHeight();
                jncVar.h = (int) (((uj8Var.getMeasuredWidth() - pl.M(16.0f)) - f) - i);
                jncVar.i = measuredHeight;
                View view2 = jncVar.v;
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
                ((vx9) obj).k(f);
                return;
            case 15:
                x4a x4aVar = (x4a) obj;
                jnc jncVar2 = x4aVar.r.P;
                int measuredHeight2 = x4aVar.getMeasuredHeight();
                jncVar2.h = (int) (((x4aVar.getMeasuredWidth() - pl.M(16.0f)) - f) - 0.0f);
                jncVar2.i = measuredHeight2;
                View view3 = jncVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                ila ilaVar = (ila) obj;
                float f8 = f / 1000.0f;
                gta gtaVar = ilaVar.c;
                gtaVar.setAlpha(f8);
                v79 v79Var = ilaVar.b;
                float f9 = 1.0f - f8;
                v79Var.setAlpha(f9);
                gtaVar.setTranslationX(f9 * (-pl.M(10.0f)));
                v79Var.setTranslationX(f8 * pl.M(10.0f));
                return;
            case 17:
                qeb qebVar = (qeb) obj;
                qebVar.d0 = f;
                qebVar.f0 = f2;
                return;
            case 18:
                x9c x9cVar = (x9c) obj;
                x9cVar.L = f;
                x9cVar.c();
                return;
            case 19:
                e1d e1dVar = (e1d) obj;
                e1dVar.e = f;
                e1dVar.setScaleX(f);
                e1dVar.setScaleY(f);
                return;
            case 20:
                x1d x1dVar = (x1d) obj;
                x1dVar.c0 = f;
                x1dVar.G0();
                return;
            default:
                ((w1d) obj).d.setConversionWobble(f);
                return;
        }
    }
}
