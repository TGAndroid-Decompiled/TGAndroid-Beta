package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ij3 implements tm5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public ij3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(nkb nkbVar, RectF rectF) {
        byte b = this.a;
        nkbVar.b = true;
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
                rl3 rl3Var = (rl3) eVar;
                kl3 kl3Var = (kl3) frameLayout;
                PointF pointF = (PointF) obj;
                yk3 yk3Var = rl3Var.D0;
                int i2 = 0;
                if (yk3Var != null) {
                    i = (int) (yk3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                ql3[] ql3VarArr = rl3Var.f0;
                int length = ql3VarArr.length;
                while (i2 < length) {
                    ql3 ql3Var = ql3VarArr[i2];
                    if (ql3Var != null && ql3Var.getVisibility() == 0 && ql3Var.getAlpha() > 0.0f) {
                        float t3 = rl3Var.t3();
                        if (ql3Var.G != null && t3 > 0.0f) {
                            if (zoc.b(ql3Var.a, kl3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                ql3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            nl3 nl3Var = ql3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            rl0.b(nl3Var, canvas2, rectF2, nl3Var, kl3Var, 255 - i);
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
                yk3 yk3Var2 = rl3Var.D0;
                if (yk3Var2 != null && yk3Var2.getVisibility() == 0 && rl3Var.D0.getAlpha() > 0.0f) {
                    yk3 yk3Var3 = rl3Var.D0;
                    rl0.b(yk3Var3, canvas3, rectF3, yk3Var3, kl3Var, i);
                    return;
                }
                return;
            default:
                p7b p7bVar = (p7b) eVar;
                rd rdVar = (rd) obj;
                o6b o6bVar = p7bVar.T;
                if (o6bVar != null) {
                    rl0.a(o6bVar, canvas, rectF, o6bVar, frameLayout);
                }
                uh1 uh1Var = p7bVar.j0;
                if (uh1Var != null) {
                    mc9 mc9Var = uh1Var.G;
                    rl0.a(mc9Var, canvas, rectF, mc9Var, frameLayout);
                }
                jk1 jk1Var = p7bVar.k0;
                if (jk1Var != null && jk1Var.getParent() == p7bVar.i0 && p7bVar.k0.getVisibility() == 0) {
                    p7bVar.k0.d(canvas, rectF, rdVar);
                    return;
                }
                return;
        }
    }
}
