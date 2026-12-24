package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class fk3 implements vp5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public fk3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        byte b = this.a;
        erbVar.b = true;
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
                om3 om3Var = (om3) eVar;
                hm3 hm3Var = (hm3) frameLayout;
                PointF pointF = (PointF) obj;
                ul3 ul3Var = om3Var.D0;
                int i2 = 0;
                if (ul3Var != null) {
                    i = (int) (ul3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                nm3[] nm3VarArr = om3Var.f0;
                int length = nm3VarArr.length;
                while (i2 < length) {
                    nm3 nm3Var = nm3VarArr[i2];
                    if (nm3Var != null && nm3Var.getVisibility() == 0 && nm3Var.getAlpha() > 0.0f) {
                        float t3 = om3Var.t3();
                        if (nm3Var.G != null && t3 > 0.0f) {
                            if (rwc.b(nm3Var.a, hm3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                nm3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            km3 km3Var = nm3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            dm0.b(km3Var, canvas2, rectF2, km3Var, hm3Var, 255 - i);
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
                ul3 ul3Var2 = om3Var.D0;
                if (ul3Var2 != null && ul3Var2.getVisibility() == 0 && om3Var.D0.getAlpha() > 0.0f) {
                    ul3 ul3Var3 = om3Var.D0;
                    dm0.b(ul3Var3, canvas3, rectF3, ul3Var3, hm3Var, i);
                    return;
                }
                return;
            default:
                pdb pdbVar = (pdb) eVar;
                fe feVar = (fe) obj;
                pcb pcbVar = pdbVar.T;
                if (pcbVar != null) {
                    dm0.a(pcbVar, canvas, rectF, pcbVar, frameLayout);
                }
                ci1 ci1Var = pdbVar.j0;
                if (ci1Var != null) {
                    bi9 bi9Var = ci1Var.G;
                    dm0.a(bi9Var, canvas, rectF, bi9Var, frameLayout);
                }
                sk1 sk1Var = pdbVar.k0;
                if (sk1Var != null && sk1Var.getParent() == pdbVar.i0 && pdbVar.k0.getVisibility() == 0) {
                    pdbVar.k0.d(canvas, rectF, feVar);
                    return;
                }
                return;
        }
    }
}
