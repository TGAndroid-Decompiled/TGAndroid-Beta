package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ce8 extends FrameLayout {
    public final byte a;
    public final bf8 b;

    public ce8(bf8 bf8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bf8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                if (bf8Var.g2.getVisibility() == 0 && bf8Var.g2.getLayoutParams().width != (x = (int) (((bf8Var.b2.getX() + bf8Var.b2.getMeasuredWidth()) - bf8Var.g2.getX()) + bm.M(10.0f)))) {
                    bf8Var.g2.getLayoutParams().width = x;
                    bf8Var.g2.invalidate();
                    bf8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (bf8Var.e1 && bf8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - bf8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar = bf8Var.u0;
                    if (!bf8Var.w0) {
                        f = 0.0f;
                    }
                    float e = gnVar.e(false, f);
                    canvas.scale(e, e, bf8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = bf8Var.s0;
                    ioVar.C = 255;
                    ioVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (bf8Var.e1 && bf8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - bf8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar2 = bf8Var.t0;
                    if (!bf8Var.v0) {
                        f = 0.0f;
                    }
                    float e2 = gnVar2.e(false, f);
                    canvas.scale(e2, e2, bf8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = bf8Var.r0;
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
        bf8 bf8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == bf8Var.s0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == bf8Var.r0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
