package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class tk3 implements lp5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public tk3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(wmb wmbVar, RectF rectF) {
        byte b = this.a;
        wmbVar.b = true;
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
                zm3 zm3Var = (zm3) eVar;
                sm3 sm3Var = (sm3) frameLayout;
                PointF pointF = (PointF) obj;
                hm3 hm3Var = zm3Var.G0;
                int i2 = 0;
                if (hm3Var != null) {
                    i = (int) (hm3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                ym3[] ym3VarArr = zm3Var.i0;
                int length = ym3VarArr.length;
                while (i2 < length) {
                    ym3 ym3Var = ym3VarArr[i2];
                    if (ym3Var != null && ym3Var.getVisibility() == 0 && ym3Var.getAlpha() > 0.0f) {
                        float A3 = zm3Var.A3();
                        if (ym3Var.J != null && A3 > 0.0f) {
                            if (wff.b(ym3Var.a, sm3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                ym3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            vm3 vm3Var = ym3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            vm0.b(vm3Var, canvas2, rectF2, vm3Var, sm3Var, 255 - i);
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
                hm3 hm3Var2 = zm3Var.G0;
                if (hm3Var2 != null && hm3Var2.getVisibility() == 0 && zm3Var.G0.getAlpha() > 0.0f) {
                    hm3 hm3Var3 = zm3Var.G0;
                    vm0.b(hm3Var3, canvas3, rectF3, hm3Var3, sm3Var, i);
                    return;
                }
                return;
            default:
                z9b z9bVar = (z9b) eVar;
                bf bfVar = (bf) obj;
                qz5 qz5Var = z9bVar.W;
                if (qz5Var != null) {
                    vm0.a(qz5Var, canvas, rectF, qz5Var, frameLayout);
                }
                gi1 gi1Var = z9bVar.m0;
                if (gi1Var != null) {
                    kf9 kf9Var = gi1Var.J;
                    vm0.a(kf9Var, canvas, rectF, kf9Var, frameLayout);
                }
                yk1 yk1Var = z9bVar.n0;
                if (yk1Var != null && yk1Var.getParent() == z9bVar.l0 && z9bVar.n0.getVisibility() == 0) {
                    z9bVar.n0.d(canvas, rectF, bfVar);
                    return;
                }
                return;
        }
    }
}
