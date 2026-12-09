package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ns8 extends io {
    public final byte s;
    public final ps8 w;

    public ns8(ps8 ps8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = ps8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        ps8 ps8Var = this.w;
        switch (b) {
            case 0:
                if (ps8Var.P > 0.0f) {
                    if (ps8Var.O == null) {
                        ps8Var.O = new bk2(ps8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - ps8Var.P) * bm.M(24.0f));
                    ps8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    ps8Var.O.setAlpha((int) (ps8Var.P * 255.0f));
                    ps8Var.O.draw(canvas);
                    invalidate();
                }
                float f = ps8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ps8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ps8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (ps8Var.P > 0.0f) {
                    if (ps8Var.O == null) {
                        ps8Var.O = new bk2(ps8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - ps8Var.P) * bm.M(24.0f));
                    ps8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    ps8Var.O.setAlpha((int) (ps8Var.P * 255.0f));
                    ps8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = ps8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ps8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ps8Var.P * 0.4f));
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
