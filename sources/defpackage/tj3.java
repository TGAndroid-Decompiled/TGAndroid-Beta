package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class tj3 implements lo5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public tj3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(enb enbVar, RectF rectF) {
        byte b = this.a;
        enbVar.b = true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        int i;
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var = (bm3) eVar;
                ul3 ul3Var = (ul3) frameLayout;
                PointF pointF = (PointF) obj;
                il3 il3Var = bm3Var.D0;
                int i2 = 0;
                if (il3Var != null) {
                    i = (int) (il3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                am3[] am3VarArr = bm3Var.f0;
                int length = am3VarArr.length;
                while (i2 < length) {
                    am3 am3Var = am3VarArr[i2];
                    if (am3Var != null && am3Var.getVisibility() == 0 && am3Var.getAlpha() > 0.0f) {
                        float s3 = bm3Var.s3();
                        if (am3Var.G != null && s3 > 0.0f) {
                            if (prc.b(am3Var.a, ul3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                am3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            xl3 xl3Var = am3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            dm0.b(xl3Var, canvas2, rectF2, xl3Var, ul3Var, 255 - i);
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
                il3 il3Var2 = bm3Var.D0;
                if (il3Var2 != null && il3Var2.getVisibility() == 0 && bm3Var.D0.getAlpha() > 0.0f) {
                    il3 il3Var3 = bm3Var.D0;
                    dm0.b(il3Var3, canvas3, rectF3, il3Var3, ul3Var, i);
                    return;
                }
                return;
            default:
                hab habVar = (hab) eVar;
                fe feVar = (fe) obj;
                h9b h9bVar = habVar.T;
                if (h9bVar != null) {
                    dm0.a(h9bVar, canvas, rectF, h9bVar, frameLayout);
                }
                ei1 ei1Var = habVar.j0;
                if (ei1Var != null) {
                    hf9 hf9Var = ei1Var.G;
                    dm0.a(hf9Var, canvas, rectF, hf9Var, frameLayout);
                }
                vk1 vk1Var = habVar.k0;
                if (vk1Var != null && vk1Var.getParent() == habVar.i0 && habVar.k0.getVisibility() == 0) {
                    habVar.k0.d(canvas, rectF, feVar);
                    return;
                }
                return;
        }
    }
}
