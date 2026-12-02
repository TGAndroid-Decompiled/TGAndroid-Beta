package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class j22 {
    public final byte a;
    public final k22 b;

    public j22(k22 k22Var, byte b) {
        this.a = b;
        this.b = k22Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        k22 k22Var = this.b;
        switch (b) {
            case 0:
                k22Var.g(canvas, rectF);
                return;
            case 1:
                mc9 mc9Var = (mc9) k22Var.y;
                int width = mc9Var.getWidth();
                int height = mc9Var.getHeight();
                if ((mc9Var.getParent() instanceof ViewGroup) && ((ViewGroup) mc9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (mc9Var.getClipToPadding()) {
                    canvas.clipRect(mc9Var.getPaddingLeft(), mc9Var.getPaddingTop(), width - mc9Var.getPaddingRight(), height - mc9Var.getPaddingBottom());
                }
                mc9Var.e(canvas, rectF);
                return;
            default:
                k22Var.f(canvas, rectF);
                return;
        }
    }
}
