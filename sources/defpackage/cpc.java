package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class cpc extends e9b {
    public final b73 b0;
    public final fpc c0;

    public cpc(fpc fpcVar, Context context) {
        super(context);
        this.c0 = fpcVar;
        this.b0 = new b73((byte) 13);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = cn.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        i9b.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = cn.P;
        rectF.set((getWidth() - M) - cn.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
