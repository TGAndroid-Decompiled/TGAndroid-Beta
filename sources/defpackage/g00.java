package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class g00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final m00 c;

    public g00(m00 m00Var, Context context) {
        super(context);
        this.c = m00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        m00 m00Var = this.c;
        h00 h00Var = m00Var.R1;
        FrameLayout frameLayout = h00Var.b;
        RectF rectF = this.a;
        if (pqc.c(frameLayout, this, rectF)) {
            TextView textView = m00Var.S1;
            RectF rectF2 = this.b;
            if (pqc.c(textView, this, rectF2)) {
                float M = rectF2.right - pl.M(32.0f);
                float centerY = rectF2.centerY() - pl.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(pl.M(32.0f) / rectF.width(), pl.M(32.0f) / rectF.height());
                    h00Var.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
