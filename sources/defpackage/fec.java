package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class fec extends lza {
    public final lp3 V;
    public final iec W;

    public fec(iec iecVar, Context context) {
        super(context);
        this.W = iecVar;
        this.V = new lp3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = bm.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        pza.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = bm.P;
        rectF.set((getWidth() - M) - bm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.q(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
