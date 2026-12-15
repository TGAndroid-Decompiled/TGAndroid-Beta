package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ht8 extends jo {
    public final byte s;
    public final jt8 w;

    public ht8(jt8 jt8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = jt8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        jt8 jt8Var = this.w;
        switch (b) {
            case 0:
                if (jt8Var.P > 0.0f) {
                    if (jt8Var.O == null) {
                        jt8Var.O = new nk2(jt8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - jt8Var.P) * bm.M(24.0f));
                    jt8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    jt8Var.O.setAlpha((int) (jt8Var.P * 255.0f));
                    jt8Var.O.draw(canvas);
                    invalidate();
                }
                float f = jt8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (jt8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (jt8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (jt8Var.P > 0.0f) {
                    if (jt8Var.O == null) {
                        jt8Var.O = new nk2(jt8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - jt8Var.P) * bm.M(24.0f));
                    jt8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    jt8Var.O.setAlpha((int) (jt8Var.P * 255.0f));
                    jt8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = jt8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (jt8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (jt8Var.P * 0.4f));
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
