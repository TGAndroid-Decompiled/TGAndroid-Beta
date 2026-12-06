package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class oj3 implements hn5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public oj3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(imb imbVar, RectF rectF) {
        byte b = this.a;
        imbVar.b = true;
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
                xl3 xl3Var = (xl3) eVar;
                ql3 ql3Var = (ql3) frameLayout;
                PointF pointF = (PointF) obj;
                el3 el3Var = xl3Var.D0;
                int i2 = 0;
                if (el3Var != null) {
                    i = (int) (el3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                wl3[] wl3VarArr = xl3Var.f0;
                int length = wl3VarArr.length;
                while (i2 < length) {
                    wl3 wl3Var = wl3VarArr[i2];
                    if (wl3Var != null && wl3Var.getVisibility() == 0 && wl3Var.getAlpha() > 0.0f) {
                        float s3 = xl3Var.s3();
                        if (wl3Var.G != null && s3 > 0.0f) {
                            if (wqc.b(wl3Var.a, ql3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                wl3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            tl3 tl3Var = wl3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            yl0.b(tl3Var, canvas2, rectF2, tl3Var, ql3Var, 255 - i);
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
                el3 el3Var2 = xl3Var.D0;
                if (el3Var2 != null && el3Var2.getVisibility() == 0 && xl3Var.D0.getAlpha() > 0.0f) {
                    el3 el3Var3 = xl3Var.D0;
                    yl0.b(el3Var3, canvas3, rectF3, el3Var3, ql3Var, i);
                    return;
                }
                return;
            default:
                l9b l9bVar = (l9b) eVar;
                yd ydVar = (yd) obj;
                l8b l8bVar = l9bVar.T;
                if (l8bVar != null) {
                    yl0.a(l8bVar, canvas, rectF, l8bVar, frameLayout);
                }
                ai1 ai1Var = l9bVar.j0;
                if (ai1Var != null) {
                    ce9 ce9Var = ai1Var.G;
                    yl0.a(ce9Var, canvas, rectF, ce9Var, frameLayout);
                }
                pk1 pk1Var = l9bVar.k0;
                if (pk1Var != null && pk1Var.getParent() == l9bVar.i0 && l9bVar.k0.getVisibility() == 0) {
                    l9bVar.k0.d(canvas, rectF, ydVar);
                    return;
                }
                return;
        }
    }
}
