package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class dp8 extends hn {
    public final byte s;
    public final fp8 w;

    public dp8(fp8 fp8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = fp8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        fp8 fp8Var = this.w;
        switch (b) {
            case 0:
                if (fp8Var.P > 0.0f) {
                    if (fp8Var.O == null) {
                        fp8Var.O = new fj2(fp8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - fp8Var.P) * gl.M(24.0f));
                    fp8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    fp8Var.O.setAlpha((int) (fp8Var.P * 255.0f));
                    fp8Var.O.draw(canvas);
                    invalidate();
                }
                float f = fp8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (fp8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (fp8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (fp8Var.P > 0.0f) {
                    if (fp8Var.O == null) {
                        fp8Var.O = new fj2(fp8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - fp8Var.P) * gl.M(24.0f));
                    fp8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    fp8Var.O.setAlpha((int) (fp8Var.P * 255.0f));
                    fp8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = fp8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (fp8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (fp8Var.P * 0.4f));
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
