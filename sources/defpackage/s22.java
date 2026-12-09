package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class s22 {
    public final byte a;
    public final t22 b;

    public s22(t22 t22Var, byte b) {
        this.a = b;
        this.b = t22Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        t22 t22Var = this.b;
        switch (b) {
            case 0:
                t22Var.g(canvas, rectF);
                return;
            case 1:
                hf9 hf9Var = (hf9) t22Var.y;
                int width = hf9Var.getWidth();
                int height = hf9Var.getHeight();
                if ((hf9Var.getParent() instanceof ViewGroup) && ((ViewGroup) hf9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (hf9Var.getClipToPadding()) {
                    canvas.clipRect(hf9Var.getPaddingLeft(), hf9Var.getPaddingTop(), width - hf9Var.getPaddingRight(), height - hf9Var.getPaddingBottom());
                }
                hf9Var.f(canvas, rectF);
                return;
            default:
                t22Var.f(canvas, rectF);
                return;
        }
    }
}
