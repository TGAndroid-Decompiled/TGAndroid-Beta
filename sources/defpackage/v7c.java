package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class v7c extends nta {
    public final cn3 V;
    public final y7c W;

    public v7c(y7c y7cVar, Context context) {
        super(context);
        this.W = y7cVar;
        this.V = new cn3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = hl.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        rta.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = hl.P;
        rectF.set((getWidth() - M) - hl.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
