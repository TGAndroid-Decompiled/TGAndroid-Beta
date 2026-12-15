package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class q00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final w00 c;

    public q00(w00 w00Var, Context context) {
        super(context);
        this.c = w00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        w00 w00Var = this.c;
        r00 r00Var = w00Var.R1;
        FrameLayout frameLayout = r00Var.b;
        RectF rectF = this.a;
        if (ktc.c(frameLayout, this, rectF)) {
            TextView textView = w00Var.S1;
            RectF rectF2 = this.b;
            if (ktc.c(textView, this, rectF2)) {
                float M = rectF2.right - bm.M(32.0f);
                float centerY = rectF2.centerY() - bm.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(bm.M(32.0f) / rectF.width(), bm.M(32.0f) / rectF.height());
                    r00Var.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
