package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class f10 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final l10 c;

    public f10(l10 l10Var, Context context) {
        super(context);
        this.c = l10Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        l10 l10Var = this.c;
        g10 g10Var = l10Var.U1;
        FrameLayout frameLayout = g10Var.b;
        RectF rectF = this.a;
        if (tjf.c(frameLayout, this, rectF)) {
            TextView textView = l10Var.V1;
            RectF rectF2 = this.b;
            if (tjf.c(textView, this, rectF2)) {
                float M = rectF2.right - nm.M(32.0f);
                float centerY = rectF2.centerY() - nm.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(nm.M(32.0f) / rectF.width(), nm.M(32.0f) / rectF.height());
                    g10Var.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
