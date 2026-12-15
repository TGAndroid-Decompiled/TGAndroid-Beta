package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class gt8 extends jo {
    public final byte s;
    public final it8 w;

    public gt8(it8 it8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = it8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        it8 it8Var = this.w;
        switch (b) {
            case 0:
                if (it8Var.P > 0.0f) {
                    if (it8Var.O == null) {
                        it8Var.O = new nk2(it8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - it8Var.P) * bm.M(24.0f));
                    it8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    it8Var.O.setAlpha((int) (it8Var.P * 255.0f));
                    it8Var.O.draw(canvas);
                    invalidate();
                }
                float f = it8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (it8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (it8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (it8Var.P > 0.0f) {
                    if (it8Var.O == null) {
                        it8Var.O = new nk2(it8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - it8Var.P) * bm.M(24.0f));
                    it8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    it8Var.O.setAlpha((int) (it8Var.P * 255.0f));
                    it8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = it8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (it8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (it8Var.P * 0.4f));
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
