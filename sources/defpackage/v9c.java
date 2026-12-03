package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class v9c extends lva {
    public final oo3 V;
    public final y9c W;

    public v9c(y9c y9cVar, Context context) {
        super(context);
        this.W = y9cVar;
        this.V = new oo3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = pl.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        pva.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = pl.P;
        rectF.set((getWidth() - M) - pl.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
