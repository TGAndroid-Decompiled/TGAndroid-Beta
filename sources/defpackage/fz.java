package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class fz extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final lz c;

    public fz(lz lzVar, Context context) {
        super(context);
        this.c = lzVar;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        lz lzVar = this.c;
        gz gzVar = lzVar.V1;
        FrameLayout frameLayout = gzVar.b;
        RectF rectF = this.a;
        if (xmc.c(frameLayout, this, rectF)) {
            TextView textView = lzVar.W1;
            RectF rectF2 = this.b;
            if (xmc.c(textView, this, rectF2)) {
                float M = rectF2.right - hl.M(32.0f);
                float centerY = rectF2.centerY() - hl.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(hl.M(32.0f) / rectF.width(), hl.M(32.0f) / rectF.height());
                    gzVar.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
