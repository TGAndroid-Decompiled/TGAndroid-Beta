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
                lc9 lc9Var = (lc9) k22Var.y;
                int width = lc9Var.getWidth();
                int height = lc9Var.getHeight();
                if ((lc9Var.getParent() instanceof ViewGroup) && ((ViewGroup) lc9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (lc9Var.getClipToPadding()) {
                    canvas.clipRect(lc9Var.getPaddingLeft(), lc9Var.getPaddingTop(), width - lc9Var.getPaddingRight(), height - lc9Var.getPaddingBottom());
                }
                lc9Var.e(canvas, rectF);
                return;
            default:
                k22Var.f(canvas, rectF);
                return;
        }
    }
}
