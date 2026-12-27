package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class g42 {
    public final byte a;
    public final h42 b;

    public g42(h42 h42Var, byte b) {
        this.a = b;
        this.b = h42Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        h42 h42Var = this.b;
        switch (b) {
            case 0:
                h42Var.g(canvas, rectF);
                return;
            case 1:
                oo9 oo9Var = (oo9) h42Var.y;
                int width = oo9Var.getWidth();
                int height = oo9Var.getHeight();
                if ((oo9Var.getParent() instanceof ViewGroup) && ((ViewGroup) oo9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (oo9Var.getClipToPadding()) {
                    canvas.clipRect(oo9Var.getPaddingLeft(), oo9Var.getPaddingTop(), width - oo9Var.getPaddingRight(), height - oo9Var.getPaddingBottom());
                }
                oo9Var.e(canvas, rectF);
                return;
            default:
                h42Var.f(canvas, rectF);
                return;
        }
    }
}
