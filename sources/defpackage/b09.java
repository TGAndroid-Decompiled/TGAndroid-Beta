package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class b09 extends ko {
    public final byte s;
    public final d09 w;

    public b09(d09 d09Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = d09Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        d09 d09Var = this.w;
        switch (b) {
            case 0:
                if (d09Var.U > 0.0f) {
                    if (d09Var.T == null) {
                        d09Var.T = new ql2(d09Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - d09Var.U) * cm.M(24.0f));
                    d09Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    d09Var.T.setAlpha((int) (d09Var.U * 255.0f));
                    d09Var.T.draw(canvas);
                    invalidate();
                }
                float f = d09Var.U;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (d09Var.U * cm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (d09Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (d09Var.U > 0.0f) {
                    if (d09Var.T == null) {
                        d09Var.T = new ql2(d09Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - d09Var.U) * cm.M(24.0f));
                    d09Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    d09Var.T.setAlpha((int) (d09Var.U * 255.0f));
                    d09Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = d09Var.U;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (d09Var.U * cm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (d09Var.U * 0.4f));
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
