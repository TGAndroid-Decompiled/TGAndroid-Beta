package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class pbc extends hxa {
    public final uo3 V;
    public final sbc W;

    public pbc(sbc sbcVar, Context context) {
        super(context);
        this.W = sbcVar;
        this.V = new uo3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = ul.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        lxa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = ul.P;
        rectF.set((getWidth() - M) - ul.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
