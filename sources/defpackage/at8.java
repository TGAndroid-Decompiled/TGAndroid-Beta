package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class at8 extends vo {
    public final byte s;
    public final ct8 w;

    public at8(ct8 ct8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = ct8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        ct8 ct8Var = this.w;
        switch (b) {
            case 0:
                if (ct8Var.U > 0.0f) {
                    if (ct8Var.T == null) {
                        ct8Var.T = new xj2(ct8Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - ct8Var.U) * nm.M(24.0f));
                    ct8Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    ct8Var.T.setAlpha((int) (ct8Var.U * 255.0f));
                    ct8Var.T.draw(canvas);
                    invalidate();
                }
                float f = ct8Var.U;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ct8Var.U * nm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ct8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (ct8Var.U > 0.0f) {
                    if (ct8Var.T == null) {
                        ct8Var.T = new xj2(ct8Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - ct8Var.U) * nm.M(24.0f));
                    ct8Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    ct8Var.T.setAlpha((int) (ct8Var.U * 255.0f));
                    ct8Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = ct8Var.U;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ct8Var.U * nm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ct8Var.U * 0.4f));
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
