package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class cp8 extends hn {
    public final byte s;
    public final ep8 w;

    public cp8(ep8 ep8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = ep8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        ep8 ep8Var = this.w;
        switch (b) {
            case 0:
                if (ep8Var.P > 0.0f) {
                    if (ep8Var.O == null) {
                        ep8Var.O = new fj2(ep8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - ep8Var.P) * gl.M(24.0f));
                    ep8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    ep8Var.O.setAlpha((int) (ep8Var.P * 255.0f));
                    ep8Var.O.draw(canvas);
                    invalidate();
                }
                float f = ep8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ep8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ep8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (ep8Var.P > 0.0f) {
                    if (ep8Var.O == null) {
                        ep8Var.O = new fj2(ep8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - ep8Var.P) * gl.M(24.0f));
                    ep8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    ep8Var.O.setAlpha((int) (ep8Var.P * 255.0f));
                    ep8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = ep8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ep8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ep8Var.P * 0.4f));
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
