package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ir8 extends ao {
    public final byte s;
    public final kr8 w;

    public ir8(kr8 kr8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = kr8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        kr8 kr8Var = this.w;
        switch (b) {
            case 0:
                if (kr8Var.P > 0.0f) {
                    if (kr8Var.O == null) {
                        kr8Var.O = new xj2(kr8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - kr8Var.P) * ul.M(24.0f));
                    kr8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    kr8Var.O.setAlpha((int) (kr8Var.P * 255.0f));
                    kr8Var.O.draw(canvas);
                    invalidate();
                }
                float f = kr8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (kr8Var.P * ul.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (kr8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (kr8Var.P > 0.0f) {
                    if (kr8Var.O == null) {
                        kr8Var.O = new xj2(kr8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - kr8Var.P) * ul.M(24.0f));
                    kr8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    kr8Var.O.setAlpha((int) (kr8Var.P * 255.0f));
                    kr8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = kr8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (kr8Var.P * ul.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (kr8Var.P * 0.4f));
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
