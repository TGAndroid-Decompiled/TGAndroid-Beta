package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class pi3 implements yl5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public pi3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(qjb qjbVar, RectF rectF) {
        byte b = this.a;
        qjbVar.b = true;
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
                yk3 yk3Var = (yk3) eVar;
                rk3 rk3Var = (rk3) frameLayout;
                PointF pointF = (PointF) obj;
                fk3 fk3Var = yk3Var.D0;
                int i2 = 0;
                if (fk3Var != null) {
                    i = (int) (fk3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                xk3[] xk3VarArr = yk3Var.f0;
                int length = xk3VarArr.length;
                while (i2 < length) {
                    xk3 xk3Var = xk3VarArr[i2];
                    if (xk3Var != null && xk3Var.getVisibility() == 0 && xk3Var.getAlpha() > 0.0f) {
                        float s3 = yk3Var.s3();
                        if (xk3Var.G != null && s3 > 0.0f) {
                            if (xnc.b(xk3Var.a, rk3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                xk3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            uk3 uk3Var = xk3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            fl0.b(uk3Var, canvas2, rectF2, uk3Var, rk3Var, 255 - i);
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
                fk3 fk3Var2 = yk3Var.D0;
                if (fk3Var2 != null && fk3Var2.getVisibility() == 0 && yk3Var.D0.getAlpha() > 0.0f) {
                    fk3 fk3Var3 = yk3Var.D0;
                    fl0.b(fk3Var3, canvas3, rectF3, fk3Var3, rk3Var, i);
                    return;
                }
                return;
            default:
                s6b s6bVar = (s6b) eVar;
                jd jdVar = (jd) obj;
                r5b r5bVar = s6bVar.T;
                if (r5bVar != null) {
                    fl0.a(r5bVar, canvas, rectF, r5bVar, frameLayout);
                }
                hh1 hh1Var = s6bVar.j0;
                if (hh1Var != null) {
                    qb9 qb9Var = hh1Var.G;
                    fl0.a(qb9Var, canvas, rectF, qb9Var, frameLayout);
                }
                wj1 wj1Var = s6bVar.k0;
                if (wj1Var != null && wj1Var.getParent() == s6bVar.i0 && s6bVar.k0.getVisibility() == 0) {
                    s6bVar.k0.d(canvas, rectF, jdVar);
                    return;
                }
                return;
        }
    }
}
