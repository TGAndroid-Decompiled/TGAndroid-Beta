package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class fe8 extends FrameLayout {
    public final byte a;
    public final ef8 b;

    public fe8(ef8 ef8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ef8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                if (ef8Var.g2.getVisibility() == 0 && ef8Var.g2.getLayoutParams().width != (x = (int) (((ef8Var.b2.getX() + ef8Var.b2.getMeasuredWidth()) - ef8Var.g2.getX()) + bm.M(10.0f)))) {
                    ef8Var.g2.getLayoutParams().width = x;
                    ef8Var.g2.invalidate();
                    ef8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (ef8Var.e1 && ef8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ef8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar = ef8Var.u0;
                    if (!ef8Var.w0) {
                        f = 0.0f;
                    }
                    float e = gnVar.e(false, f);
                    canvas.scale(e, e, ef8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = ef8Var.s0;
                    ioVar.C = 255;
                    ioVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (ef8Var.e1 && ef8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ef8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar2 = ef8Var.t0;
                    if (!ef8Var.v0) {
                        f = 0.0f;
                    }
                    float e2 = gnVar2.e(false, f);
                    canvas.scale(e2, e2, ef8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = ef8Var.r0;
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
        ef8 ef8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == ef8Var.s0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == ef8Var.r0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
