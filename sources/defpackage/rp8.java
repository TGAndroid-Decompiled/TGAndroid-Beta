package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class rp8 extends un {
    public final byte s;
    public final tp8 w;

    public rp8(tp8 tp8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = tp8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        tp8 tp8Var = this.w;
        switch (b) {
            case 0:
                if (tp8Var.P > 0.0f) {
                    if (tp8Var.O == null) {
                        tp8Var.O = new sj2(tp8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - tp8Var.P) * ol.M(24.0f));
                    tp8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    tp8Var.O.setAlpha((int) (tp8Var.P * 255.0f));
                    tp8Var.O.draw(canvas);
                    invalidate();
                }
                float f = tp8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (tp8Var.P * ol.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (tp8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (tp8Var.P > 0.0f) {
                    if (tp8Var.O == null) {
                        tp8Var.O = new sj2(tp8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - tp8Var.P) * ol.M(24.0f));
                    tp8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    tp8Var.O.setAlpha((int) (tp8Var.P * 255.0f));
                    tp8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = tp8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (tp8Var.P * ol.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (tp8Var.P * 0.4f));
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
