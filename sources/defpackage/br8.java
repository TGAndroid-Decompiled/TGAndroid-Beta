package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class br8 extends vn {
    public final byte s;
    public final dr8 w;

    public br8(dr8 dr8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = dr8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        dr8 dr8Var = this.w;
        switch (b) {
            case 0:
                if (dr8Var.P > 0.0f) {
                    if (dr8Var.O == null) {
                        dr8Var.O = new sj2(dr8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - dr8Var.P) * pl.M(24.0f));
                    dr8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    dr8Var.O.setAlpha((int) (dr8Var.P * 255.0f));
                    dr8Var.O.draw(canvas);
                    invalidate();
                }
                float f = dr8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (dr8Var.P * pl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (dr8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (dr8Var.P > 0.0f) {
                    if (dr8Var.O == null) {
                        dr8Var.O = new sj2(dr8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - dr8Var.P) * pl.M(24.0f));
                    dr8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    dr8Var.O.setAlpha((int) (dr8Var.P * 255.0f));
                    dr8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = dr8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (dr8Var.P * pl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (dr8Var.P * 0.4f));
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
