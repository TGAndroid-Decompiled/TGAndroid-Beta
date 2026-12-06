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
                ce9 ce9Var = (ce9) p22Var.y;
                int width = ce9Var.getWidth();
                int height = ce9Var.getHeight();
                if ((ce9Var.getParent() instanceof ViewGroup) && ((ViewGroup) ce9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (ce9Var.getClipToPadding()) {
                    canvas.clipRect(ce9Var.getPaddingLeft(), ce9Var.getPaddingTop(), width - ce9Var.getPaddingRight(), height - ce9Var.getPaddingBottom());
                }
                ce9Var.f(canvas, rectF);
                return;
            default:
                p22Var.f(canvas, rectF);
                return;
        }
    }
}
