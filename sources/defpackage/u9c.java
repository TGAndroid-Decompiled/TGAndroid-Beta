package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class u9c extends kva {
    public final no3 V;
    public final x9c W;

    public u9c(x9c x9cVar, Context context) {
        super(context);
        this.W = x9cVar;
        this.V = new no3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = ol.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        ova.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = ol.P;
        rectF.set((getWidth() - M) - ol.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
