package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ie8 extends FrameLayout {
    public final byte a;
    public final hf8 b;

    public ie8(hf8 hf8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hf8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                if (hf8Var.g2.getVisibility() == 0 && hf8Var.g2.getLayoutParams().width != (x = (int) (((hf8Var.b2.getX() + hf8Var.b2.getMeasuredWidth()) - hf8Var.g2.getX()) + bm.M(10.0f)))) {
                    hf8Var.g2.getLayoutParams().width = x;
                    hf8Var.g2.invalidate();
                    hf8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (hf8Var.e1 && hf8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - hf8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar = hf8Var.u0;
                    if (!hf8Var.w0) {
                        f = 0.0f;
                    }
                    float e = gnVar.e(false, f);
                    canvas.scale(e, e, hf8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = hf8Var.s0;
                    ioVar.C = 255;
                    ioVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (hf8Var.e1 && hf8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - hf8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar2 = hf8Var.t0;
                    if (!hf8Var.v0) {
                        f = 0.0f;
                    }
                    float e2 = gnVar2.e(false, f);
                    canvas.scale(e2, e2, hf8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = hf8Var.r0;
                    ioVar2.C = 255;
                    ioVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == hf8Var.s0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == hf8Var.r0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
