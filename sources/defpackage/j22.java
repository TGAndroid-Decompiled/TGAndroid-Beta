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
                td9 td9Var = (td9) k22Var.y;
                int width = td9Var.getWidth();
                int height = td9Var.getHeight();
                if ((td9Var.getParent() instanceof ViewGroup) && ((ViewGroup) td9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (td9Var.getClipToPadding()) {
                    canvas.clipRect(td9Var.getPaddingLeft(), td9Var.getPaddingTop(), width - td9Var.getPaddingRight(), height - td9Var.getPaddingBottom());
                }
                td9Var.e(canvas, rectF);
                return;
            default:
                k22Var.f(canvas, rectF);
                return;
        }
    }
}
