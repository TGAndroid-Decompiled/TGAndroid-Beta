package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class l00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final r00 c;

    public l00(r00 r00Var, Context context) {
        super(context);
        this.c = r00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        r00 r00Var = this.c;
        m00 m00Var = r00Var.R1;
        FrameLayout frameLayout = m00Var.b;
        RectF rectF = this.a;
        if (wqc.c(frameLayout, this, rectF)) {
            TextView textView = r00Var.S1;
            RectF rectF2 = this.b;
            if (wqc.c(textView, this, rectF2)) {
                float M = rectF2.right - ul.M(32.0f);
                float centerY = rectF2.centerY() - ul.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(ul.M(32.0f) / rectF.width(), ul.M(32.0f) / rectF.height());
                    m00Var.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
