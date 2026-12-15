package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class dt8 extends jo {
    public final byte s;
    public final ft8 w;

    public dt8(ft8 ft8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = ft8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        ft8 ft8Var = this.w;
        switch (b) {
            case 0:
                if (ft8Var.P > 0.0f) {
                    if (ft8Var.O == null) {
                        ft8Var.O = new nk2(ft8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - ft8Var.P) * bm.M(24.0f));
                    ft8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    ft8Var.O.setAlpha((int) (ft8Var.P * 255.0f));
                    ft8Var.O.draw(canvas);
                    invalidate();
                }
                float f = ft8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ft8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ft8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (ft8Var.P > 0.0f) {
                    if (ft8Var.O == null) {
                        ft8Var.O = new nk2(ft8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - ft8Var.P) * bm.M(24.0f));
                    ft8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    ft8Var.O.setAlpha((int) (ft8Var.P * 255.0f));
                    ft8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = ft8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ft8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ft8Var.P * 0.4f));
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
