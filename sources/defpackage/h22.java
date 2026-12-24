package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class h22 {
    public final byte a;
    public final i22 b;

    public h22(i22 i22Var, byte b) {
        this.a = b;
        this.b = i22Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        i22 i22Var = this.b;
        switch (b) {
            case 0:
                i22Var.g(canvas, rectF);
                return;
            case 1:
                bi9 bi9Var = (bi9) i22Var.y;
                int width = bi9Var.getWidth();
                int height = bi9Var.getHeight();
                if ((bi9Var.getParent() instanceof ViewGroup) && ((ViewGroup) bi9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (bi9Var.getClipToPadding()) {
                    canvas.clipRect(bi9Var.getPaddingLeft(), bi9Var.getPaddingTop(), width - bi9Var.getPaddingRight(), height - bi9Var.getPaddingBottom());
                }
                bi9Var.e(canvas, rectF);
                return;
            default:
                i22Var.f(canvas, rectF);
                return;
        }
    }
}
