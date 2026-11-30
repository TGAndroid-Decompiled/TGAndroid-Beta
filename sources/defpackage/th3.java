package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class th3 implements xj5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public th3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(hhb hhbVar, RectF rectF) {
        byte b = this.a;
        hhbVar.b = true;
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
        int i;
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var = (dk3) eVar;
                wj3 wj3Var = (wj3) frameLayout;
                PointF pointF = (PointF) obj;
                kj3 kj3Var = dk3Var.D0;
                int i2 = 0;
                if (kj3Var != null) {
                    i = (int) (kj3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                ck3[] ck3VarArr = dk3Var.f0;
                int length = ck3VarArr.length;
                while (i2 < length) {
                    ck3 ck3Var = ck3VarArr[i2];
                    if (ck3Var != null && ck3Var.getVisibility() == 0 && ck3Var.getAlpha() > 0.0f) {
                        float s3 = dk3Var.s3();
                        if (ck3Var.G != null && s3 > 0.0f) {
                            if (plc.b(ck3Var.a, wj3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                ck3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            zj3 zj3Var = ck3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            uk0.b(zj3Var, canvas2, rectF2, zj3Var, wj3Var, 255 - i);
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
                kj3 kj3Var2 = dk3Var.D0;
                if (kj3Var2 != null && kj3Var2.getVisibility() == 0 && dk3Var.D0.getAlpha() > 0.0f) {
                    kj3 kj3Var3 = dk3Var.D0;
                    uk0.b(kj3Var3, canvas3, rectF3, kj3Var3, wj3Var, i);
                    return;
                }
                return;
            default:
                k4b k4bVar = (k4b) eVar;
                jd jdVar = (jd) obj;
                k3b k3bVar = k4bVar.T;
                if (k3bVar != null) {
                    uk0.a(k3bVar, canvas, rectF, k3bVar, frameLayout);
                }
                vg1 vg1Var = k4bVar.j0;
                if (vg1Var != null) {
                    l99 l99Var = vg1Var.G;
                    uk0.a(l99Var, canvas, rectF, l99Var, frameLayout);
                }
                kj1 kj1Var = k4bVar.k0;
                if (kj1Var != null && kj1Var.getParent() == k4bVar.i0 && k4bVar.k0.getVisibility() == 0) {
                    k4bVar.k0.d(canvas, rectF, jdVar);
                    return;
                }
                return;
        }
    }
}
