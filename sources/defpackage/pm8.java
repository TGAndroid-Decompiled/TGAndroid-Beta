package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class pm8 extends hn {
    public final byte s;
    public final rm8 w;

    public pm8(rm8 rm8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = rm8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        rm8 rm8Var = this.w;
        switch (b) {
            case 0:
                if (rm8Var.P > 0.0f) {
                    if (rm8Var.O == null) {
                        rm8Var.O = new li2(rm8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - rm8Var.P) * gl.M(24.0f));
                    rm8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    rm8Var.O.setAlpha((int) (rm8Var.P * 255.0f));
                    rm8Var.O.draw(canvas);
                    invalidate();
                }
                float f = rm8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (rm8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (rm8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (rm8Var.P > 0.0f) {
                    if (rm8Var.O == null) {
                        rm8Var.O = new li2(rm8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - rm8Var.P) * gl.M(24.0f));
                    rm8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    rm8Var.O.setAlpha((int) (rm8Var.P * 255.0f));
                    rm8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = rm8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (rm8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (rm8Var.P * 0.4f));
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
