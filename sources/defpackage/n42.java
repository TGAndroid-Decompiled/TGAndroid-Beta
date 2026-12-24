package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class n42 {
    public final byte a;
    public final o42 b;

    public n42(o42 o42Var, byte b) {
        this.a = b;
        this.b = o42Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        o42 o42Var = this.b;
        switch (b) {
            case 0:
                o42Var.g(canvas, rectF);
                return;
            case 1:
                uo9 uo9Var = (uo9) o42Var.y;
                int width = uo9Var.getWidth();
                int height = uo9Var.getHeight();
                if ((uo9Var.getParent() instanceof ViewGroup) && ((ViewGroup) uo9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (uo9Var.getClipToPadding()) {
                    canvas.clipRect(uo9Var.getPaddingLeft(), uo9Var.getPaddingTop(), width - uo9Var.getPaddingRight(), height - uo9Var.getPaddingBottom());
                }
                uo9Var.e(canvas, rectF);
                return;
            default:
                o42Var.f(canvas, rectF);
                return;
        }
    }
}
