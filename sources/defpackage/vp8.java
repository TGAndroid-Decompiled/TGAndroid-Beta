package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class vp8 extends xo {
    public final byte s;
    public final xp8 w;

    public vp8(xp8 xp8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = xp8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        xp8 xp8Var = this.w;
        switch (b) {
            case 0:
                if (xp8Var.U > 0.0f) {
                    if (xp8Var.T == null) {
                        xp8Var.T = new mi2(xp8Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - xp8Var.U) * pm.M(24.0f));
                    xp8Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    xp8Var.T.setAlpha((int) (xp8Var.U * 255.0f));
                    xp8Var.T.draw(canvas);
                    invalidate();
                }
                float f = xp8Var.U;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (xp8Var.U * pm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (xp8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (xp8Var.U > 0.0f) {
                    if (xp8Var.T == null) {
                        xp8Var.T = new mi2(xp8Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - xp8Var.U) * pm.M(24.0f));
                    xp8Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    xp8Var.T.setAlpha((int) (xp8Var.U * 255.0f));
                    xp8Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = xp8Var.U;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (xp8Var.U * pm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (xp8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
        }
    }
}
