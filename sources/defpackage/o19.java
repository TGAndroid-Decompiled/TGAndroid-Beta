package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class o19 extends kp {
    public final byte s;
    public final q19 w;

    public o19(q19 q19Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = q19Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        q19 q19Var = this.w;
        switch (b) {
            case 0:
                if (q19Var.U > 0.0f) {
                    if (q19Var.T == null) {
                        q19Var.T = new tm2(q19Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - q19Var.U) * cn.M(24.0f));
                    q19Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    q19Var.T.setAlpha((int) (q19Var.U * 255.0f));
                    q19Var.T.draw(canvas);
                    invalidate();
                }
                float f = q19Var.U;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (q19Var.U * cn.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (q19Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (q19Var.U > 0.0f) {
                    if (q19Var.T == null) {
                        q19Var.T = new tm2(q19Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - q19Var.U) * cn.M(24.0f));
                    q19Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    q19Var.T.setAlpha((int) (q19Var.U * 255.0f));
                    q19Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = q19Var.U;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (q19Var.U * cn.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (q19Var.U * 0.4f));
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
