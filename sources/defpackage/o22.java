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
                ag9 ag9Var = (ag9) p22Var.y;
                int width = ag9Var.getWidth();
                int height = ag9Var.getHeight();
                if ((ag9Var.getParent() instanceof ViewGroup) && ((ViewGroup) ag9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (ag9Var.getClipToPadding()) {
                    canvas.clipRect(ag9Var.getPaddingLeft(), ag9Var.getPaddingTop(), width - ag9Var.getPaddingRight(), height - ag9Var.getPaddingBottom());
                }
                ag9Var.e(canvas, rectF);
                return;
            default:
                p22Var.f(canvas, rectF);
                return;
        }
    }
}
