package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class o22 {
    public final byte a;
    public final p22 b;

    public o22(p22 p22Var, byte b) {
        this.a = b;
        this.b = p22Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        p22 p22Var = this.b;
        switch (b) {
            case 0:
                p22Var.g(canvas, rectF);
                return;
            case 1:
                dg9 dg9Var = (dg9) p22Var.y;
                int width = dg9Var.getWidth();
                int height = dg9Var.getHeight();
                if ((dg9Var.getParent() instanceof ViewGroup) && ((ViewGroup) dg9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (dg9Var.getClipToPadding()) {
                    canvas.clipRect(dg9Var.getPaddingLeft(), dg9Var.getPaddingTop(), width - dg9Var.getPaddingRight(), height - dg9Var.getPaddingBottom());
                }
                dg9Var.e(canvas, rectF);
                return;
            default:
                p22Var.f(canvas, rectF);
                return;
        }
    }
}
