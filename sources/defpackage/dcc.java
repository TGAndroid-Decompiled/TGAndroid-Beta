package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class dcc extends xxa {
    public final wo3 V;
    public final gcc W;

    public dcc(gcc gccVar, Context context) {
        super(context);
        this.W = gccVar;
        this.V = new wo3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = am.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        bya.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = am.P;
        rectF.set((getWidth() - M) - am.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
