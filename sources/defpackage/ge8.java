package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ge8 extends FrameLayout {
    public final byte a;
    public final ff8 b;

    public ge8(ff8 ff8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ff8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                if (ff8Var.g2.getVisibility() == 0 && ff8Var.g2.getLayoutParams().width != (x = (int) (((ff8Var.b2.getX() + ff8Var.b2.getMeasuredWidth()) - ff8Var.g2.getX()) + bm.M(10.0f)))) {
                    ff8Var.g2.getLayoutParams().width = x;
                    ff8Var.g2.invalidate();
                    ff8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (ff8Var.e1 && ff8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ff8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar = ff8Var.u0;
                    if (!ff8Var.w0) {
                        f = 0.0f;
                    }
                    float e = gnVar.e(false, f);
                    canvas.scale(e, e, ff8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = ff8Var.s0;
                    ioVar.C = 255;
                    ioVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (ff8Var.e1 && ff8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ff8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar2 = ff8Var.t0;
                    if (!ff8Var.v0) {
                        f = 0.0f;
                    }
                    float e2 = gnVar2.e(false, f);
                    canvas.scale(e2, e2, ff8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = ff8Var.r0;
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
        ff8 ff8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == ff8Var.s0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == ff8Var.r0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
