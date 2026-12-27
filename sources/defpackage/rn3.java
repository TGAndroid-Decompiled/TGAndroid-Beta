package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class rn3 implements av5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public rn3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(tyb tybVar, RectF rectF) {
        byte b = this.a;
        tybVar.b = true;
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
                zp3 zp3Var = (zp3) eVar;
                sp3 sp3Var = (sp3) frameLayout;
                PointF pointF = (PointF) obj;
                gp3 gp3Var = zp3Var.G0;
                int i2 = 0;
                if (gp3Var != null) {
                    i = (int) (gp3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                yp3[] yp3VarArr = zp3Var.i0;
                int length = yp3VarArr.length;
                while (i2 < length) {
                    yp3 yp3Var = yp3VarArr[i2];
                    if (yp3Var != null && yp3Var.getVisibility() == 0 && yp3Var.getAlpha() > 0.0f) {
                        float A3 = zp3Var.A3();
                        if (yp3Var.J != null && A3 > 0.0f) {
                            if (ipe.b(yp3Var.a, sp3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                yp3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            vp3 vp3Var = yp3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            rn0.b(vp3Var, canvas2, rectF2, vp3Var, sp3Var, 255 - i);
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
                gp3 gp3Var2 = zp3Var.G0;
                if (gp3Var2 != null && gp3Var2.getVisibility() == 0 && zp3Var.G0.getAlpha() > 0.0f) {
                    gp3 gp3Var3 = zp3Var.G0;
                    rn0.b(gp3Var3, canvas3, rectF3, gp3Var3, sp3Var, i);
                    return;
                }
                return;
            default:
                elb elbVar = (elb) eVar;
                ff ffVar = (ff) obj;
                fkb fkbVar = elbVar.W;
                if (fkbVar != null) {
                    rn0.a(fkbVar, canvas, rectF, fkbVar, frameLayout);
                }
                rj1 rj1Var = elbVar.m0;
                if (rj1Var != null) {
                    oo9 oo9Var = rj1Var.J;
                    rn0.a(oo9Var, canvas, rectF, oo9Var, frameLayout);
                }
                jm1 jm1Var = elbVar.n0;
                if (jm1Var != null && jm1Var.getParent() == elbVar.l0 && elbVar.n0.getVisibility() == 0) {
                    elbVar.n0.d(canvas, rectF, ffVar);
                    return;
                }
                return;
        }
    }
}
