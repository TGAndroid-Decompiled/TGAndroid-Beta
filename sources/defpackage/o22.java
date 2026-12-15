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
                gg9 gg9Var = (gg9) p22Var.y;
                int width = gg9Var.getWidth();
                int height = gg9Var.getHeight();
                if ((gg9Var.getParent() instanceof ViewGroup) && ((ViewGroup) gg9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (gg9Var.getClipToPadding()) {
                    canvas.clipRect(gg9Var.getPaddingLeft(), gg9Var.getPaddingTop(), width - gg9Var.getPaddingRight(), height - gg9Var.getPaddingBottom());
                }
                gg9Var.e(canvas, rectF);
                return;
            default:
                p22Var.f(canvas, rectF);
                return;
        }
    }
}
