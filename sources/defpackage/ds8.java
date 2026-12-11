package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ds8 extends io {
    public final byte s;
    public final fs8 w;

    public ds8(fs8 fs8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = fs8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        fs8 fs8Var = this.w;
        switch (b) {
            case 0:
                if (fs8Var.P > 0.0f) {
                    if (fs8Var.O == null) {
                        fs8Var.O = new bk2(fs8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - fs8Var.P) * am.M(24.0f));
                    fs8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    fs8Var.O.setAlpha((int) (fs8Var.P * 255.0f));
                    fs8Var.O.draw(canvas);
                    invalidate();
                }
                float f = fs8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (fs8Var.P * am.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (fs8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (fs8Var.P > 0.0f) {
                    if (fs8Var.O == null) {
                        fs8Var.O = new bk2(fs8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - fs8Var.P) * am.M(24.0f));
                    fs8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    fs8Var.O.setAlpha((int) (fs8Var.P * 255.0f));
                    fs8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = fs8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (fs8Var.P * am.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (fs8Var.P * 0.4f));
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
