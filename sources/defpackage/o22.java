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
                ye9 ye9Var = (ye9) p22Var.y;
                int width = ye9Var.getWidth();
                int height = ye9Var.getHeight();
                if ((ye9Var.getParent() instanceof ViewGroup) && ((ViewGroup) ye9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (ye9Var.getClipToPadding()) {
                    canvas.clipRect(ye9Var.getPaddingLeft(), ye9Var.getPaddingTop(), width - ye9Var.getPaddingRight(), height - ye9Var.getPaddingBottom());
                }
                ye9Var.f(canvas, rectF);
                return;
            default:
                p22Var.f(canvas, rectF);
                return;
        }
    }
}
