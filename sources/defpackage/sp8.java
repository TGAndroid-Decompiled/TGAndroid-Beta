package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class sp8 extends vn {
    public final byte s;
    public final up8 w;

    public sp8(up8 up8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = up8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        up8 up8Var = this.w;
        switch (b) {
            case 0:
                if (up8Var.P > 0.0f) {
                    if (up8Var.O == null) {
                        up8Var.O = new tj2(up8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - up8Var.P) * pl.M(24.0f));
                    up8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    up8Var.O.setAlpha((int) (up8Var.P * 255.0f));
                    up8Var.O.draw(canvas);
                    invalidate();
                }
                float f = up8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (up8Var.P * pl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (up8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (up8Var.P > 0.0f) {
                    if (up8Var.O == null) {
                        up8Var.O = new tj2(up8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - up8Var.P) * pl.M(24.0f));
                    up8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    up8Var.O.setAlpha((int) (up8Var.P * 255.0f));
                    up8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = up8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (up8Var.P * pl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (up8Var.P * 0.4f));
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
