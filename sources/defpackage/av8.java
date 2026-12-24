package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class av8 extends jo {
    public final byte s;
    public final cv8 w;

    public av8(cv8 cv8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = cv8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        cv8 cv8Var = this.w;
        switch (b) {
            case 0:
                if (cv8Var.R > 0.0f) {
                    if (cv8Var.Q == null) {
                        cv8Var.Q = new nk2(cv8Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - cv8Var.R) * bm.M(24.0f));
                    cv8Var.Q.setBounds(0, M, getWidth(), getHeight() + M);
                    cv8Var.Q.setAlpha((int) (cv8Var.R * 255.0f));
                    cv8Var.Q.draw(canvas);
                    invalidate();
                }
                float f = cv8Var.R;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (cv8Var.R * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (cv8Var.R * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (cv8Var.R > 0.0f) {
                    if (cv8Var.Q == null) {
                        cv8Var.Q = new nk2(cv8Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - cv8Var.R) * bm.M(24.0f));
                    cv8Var.Q.setBounds(0, M2, getWidth(), getHeight() + M2);
                    cv8Var.Q.setAlpha((int) (cv8Var.R * 255.0f));
                    cv8Var.Q.draw(canvas);
                    invalidate();
                }
                float f2 = cv8Var.R;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (cv8Var.R * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (cv8Var.R * 0.4f));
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
