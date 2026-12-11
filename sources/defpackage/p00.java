package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class p00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final v00 c;

    public p00(v00 v00Var, Context context) {
        super(context);
        this.c = v00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        v00 v00Var = this.c;
        q00 q00Var = v00Var.R1;
        FrameLayout frameLayout = q00Var.b;
        RectF rectF = this.a;
        if (frc.c(frameLayout, this, rectF)) {
            TextView textView = v00Var.S1;
            RectF rectF2 = this.b;
            if (frc.c(textView, this, rectF2)) {
                float M = rectF2.right - am.M(32.0f);
                float centerY = rectF2.centerY() - am.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(am.M(32.0f) / rectF.width(), am.M(32.0f) / rectF.height());
                    q00Var.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
