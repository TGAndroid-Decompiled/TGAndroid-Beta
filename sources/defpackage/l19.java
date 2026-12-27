package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class l19 extends ip {
    public final byte s;
    public final n19 w;

    public l19(n19 n19Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = n19Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        n19 n19Var = this.w;
        switch (b) {
            case 0:
                if (n19Var.U > 0.0f) {
                    if (n19Var.T == null) {
                        n19Var.T = new lm2(n19Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - n19Var.U) * an.M(24.0f));
                    n19Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    n19Var.T.setAlpha((int) (n19Var.U * 255.0f));
                    n19Var.T.draw(canvas);
                    invalidate();
                }
                float f = n19Var.U;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (n19Var.U * an.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (n19Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (n19Var.U > 0.0f) {
                    if (n19Var.T == null) {
                        n19Var.T = new lm2(n19Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - n19Var.U) * an.M(24.0f));
                    n19Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    n19Var.T.setAlpha((int) (n19Var.U * 255.0f));
                    n19Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = n19Var.U;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (n19Var.U * an.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (n19Var.U * 0.4f));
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
