package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class uk3 implements np5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public uk3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(epb epbVar, RectF rectF) {
        byte b = this.a;
        epbVar.b = true;
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        int i;
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                an3 an3Var = (an3) eVar;
                tm3 tm3Var = (tm3) frameLayout;
                PointF pointF = (PointF) obj;
                im3 im3Var = an3Var.G0;
                int i2 = 0;
                if (im3Var != null) {
                    i = (int) (im3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                zm3[] zm3VarArr = an3Var.i0;
                int length = zm3VarArr.length;
                while (i2 < length) {
                    zm3 zm3Var = zm3VarArr[i2];
                    if (zm3Var != null && zm3Var.getVisibility() == 0 && zm3Var.getAlpha() > 0.0f) {
                        float A3 = an3Var.A3();
                        if (zm3Var.J != null && A3 > 0.0f) {
                            if (tjf.b(zm3Var.a, tm3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                zm3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            wm3 wm3Var = zm3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            vm0.b(wm3Var, canvas2, rectF2, wm3Var, tm3Var, 255 - i);
                            i2++;
                            canvas = canvas2;
                            rectF = rectF2;
                        }
                    }
                    canvas2 = canvas;
                    rectF2 = rectF;
                    i2++;
                    canvas = canvas2;
                    rectF = rectF2;
                }
                Canvas canvas3 = canvas;
                RectF rectF3 = rectF;
                im3 im3Var2 = an3Var.G0;
                if (im3Var2 != null && im3Var2.getVisibility() == 0 && an3Var.G0.getAlpha() > 0.0f) {
                    im3 im3Var3 = an3Var.G0;
                    vm0.b(im3Var3, canvas3, rectF3, im3Var3, tm3Var, i);
                    return;
                }
                return;
            default:
                sbb sbbVar = (sbb) eVar;
                bf bfVar = (bf) obj;
                rz5 rz5Var = sbbVar.W;
                if (rz5Var != null) {
                    vm0.a(rz5Var, canvas, rectF, rz5Var, frameLayout);
                }
                hi1 hi1Var = sbbVar.m0;
                if (hi1Var != null) {
                    ch9 ch9Var = hi1Var.J;
                    vm0.a(ch9Var, canvas, rectF, ch9Var, frameLayout);
                }
                zk1 zk1Var = sbbVar.n0;
                if (zk1Var != null && zk1Var.getParent() == sbbVar.l0 && sbbVar.n0.getVisibility() == 0) {
                    sbbVar.n0.d(canvas, rectF, bfVar);
                    return;
                }
                return;
        }
    }
}
