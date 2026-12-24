package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class r00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final x00 c;

    public r00(x00 x00Var, Context context) {
        super(context);
        this.c = x00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        x00 x00Var = this.c;
        s00 s00Var = x00Var.R1;
        FrameLayout frameLayout = s00Var.b;
        RectF rectF = this.a;
        if (rwc.c(frameLayout, this, rectF)) {
            TextView textView = x00Var.S1;
            RectF rectF2 = this.b;
            if (rwc.c(textView, this, rectF2)) {
                float M = rectF2.right - bm.M(32.0f);
                float centerY = rectF2.centerY() - bm.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(bm.M(32.0f) / rectF.width(), bm.M(32.0f) / rectF.height());
                    s00Var.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
