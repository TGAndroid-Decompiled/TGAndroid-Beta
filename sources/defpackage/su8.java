package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class su8 extends vo {
    public final byte s;
    public final uu8 w;

    public su8(uu8 uu8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = uu8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        uu8 uu8Var = this.w;
        switch (b) {
            case 0:
                if (uu8Var.U > 0.0f) {
                    if (uu8Var.T == null) {
                        uu8Var.T = new yj2(uu8Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - uu8Var.U) * nm.M(24.0f));
                    uu8Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    uu8Var.T.setAlpha((int) (uu8Var.U * 255.0f));
                    uu8Var.T.draw(canvas);
                    invalidate();
                }
                float f = uu8Var.U;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (uu8Var.U * nm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (uu8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (uu8Var.U > 0.0f) {
                    if (uu8Var.T == null) {
                        uu8Var.T = new yj2(uu8Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - uu8Var.U) * nm.M(24.0f));
                    uu8Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    uu8Var.T.setAlpha((int) (uu8Var.U * 255.0f));
                    uu8Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = uu8Var.U;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (uu8Var.U * nm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (uu8Var.U * 0.4f));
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
