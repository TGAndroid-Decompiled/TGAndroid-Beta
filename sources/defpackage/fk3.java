package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class fk3 implements fp5 {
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
    public final void a(lob lobVar, RectF rectF) {
        byte b = this.a;
        lobVar.b = true;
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
                nm3 nm3Var = (nm3) eVar;
                gm3 gm3Var = (gm3) frameLayout;
                PointF pointF = (PointF) obj;
                ul3 ul3Var = nm3Var.D0;
                int i2 = 0;
                if (ul3Var != null) {
                    i = (int) (ul3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                mm3[] mm3VarArr = nm3Var.f0;
                int length = mm3VarArr.length;
                while (i2 < length) {
                    mm3 mm3Var = mm3VarArr[i2];
                    if (mm3Var != null && mm3Var.getVisibility() == 0 && mm3Var.getAlpha() > 0.0f) {
                        float t3 = nm3Var.t3();
                        if (mm3Var.G != null && t3 > 0.0f) {
                            if (ysc.b(mm3Var.a, gm3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                mm3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            jm3 jm3Var = mm3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            em0.b(jm3Var, canvas2, rectF2, jm3Var, gm3Var, 255 - i);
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
                ul3 ul3Var2 = nm3Var.D0;
                if (ul3Var2 != null && ul3Var2.getVisibility() == 0 && nm3Var.D0.getAlpha() > 0.0f) {
                    ul3 ul3Var3 = nm3Var.D0;
                    em0.b(ul3Var3, canvas3, rectF3, ul3Var3, gm3Var, i);
                    return;
                }
                return;
            default:
                pbb pbbVar = (pbb) eVar;
                fe feVar = (fe) obj;
                pab pabVar = pbbVar.T;
                if (pabVar != null) {
                    em0.a(pabVar, canvas, rectF, pabVar, frameLayout);
                }
                fi1 fi1Var = pbbVar.j0;
                if (fi1Var != null) {
                    ag9 ag9Var = fi1Var.G;
                    em0.a(ag9Var, canvas, rectF, ag9Var, frameLayout);
                }
                vk1 vk1Var = pbbVar.k0;
                if (vk1Var != null && vk1Var.getParent() == pbbVar.i0 && pbbVar.k0.getVisibility() == 0) {
                    pbbVar.k0.d(canvas, rectF, feVar);
                    return;
                }
                return;
        }
    }
}
