package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class tm3 implements cu5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public tm3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(xwb xwbVar, RectF rectF) {
        byte b = this.a;
        xwbVar.b = true;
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
                bp3 bp3Var = (bp3) eVar;
                uo3 uo3Var = (uo3) frameLayout;
                PointF pointF = (PointF) obj;
                io3 io3Var = bp3Var.G0;
                int i2 = 0;
                if (io3Var != null) {
                    i = (int) (io3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                ap3[] ap3VarArr = bp3Var.i0;
                int length = ap3VarArr.length;
                while (i2 < length) {
                    ap3 ap3Var = ap3VarArr[i2];
                    if (ap3Var != null && ap3Var.getVisibility() == 0 && ap3Var.getAlpha() > 0.0f) {
                        float A3 = bp3Var.A3();
                        if (ap3Var.J != null && A3 > 0.0f) {
                            if (s3d.b(ap3Var.a, uo3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                ap3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            xo3 xo3Var = ap3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            um0.b(xo3Var, canvas2, rectF2, xo3Var, uo3Var, 255 - i);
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
                io3 io3Var2 = bp3Var.G0;
                if (io3Var2 != null && io3Var2.getVisibility() == 0 && bp3Var.G0.getAlpha() > 0.0f) {
                    io3 io3Var3 = bp3Var.G0;
                    um0.b(io3Var3, canvas3, rectF3, io3Var3, uo3Var, i);
                    return;
                }
                return;
            default:
                njb njbVar = (njb) eVar;
                ge geVar = (ge) obj;
                oib oibVar = njbVar.W;
                if (oibVar != null) {
                    um0.a(oibVar, canvas, rectF, oibVar, frameLayout);
                }
                zi1 zi1Var = njbVar.m0;
                if (zi1Var != null) {
                    bn9 bn9Var = zi1Var.J;
                    um0.a(bn9Var, canvas, rectF, bn9Var, frameLayout);
                }
                rl1 rl1Var = njbVar.n0;
                if (rl1Var != null && rl1Var.getParent() == njbVar.l0 && njbVar.n0.getVisibility() == 0) {
                    njbVar.n0.d(canvas, rectF, geVar);
                    return;
                }
                return;
        }
    }
}
