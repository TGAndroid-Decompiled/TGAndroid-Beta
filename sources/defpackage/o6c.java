package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class o6c extends fsa {
    public final zm3 V;
    public final r6c W;

    public o6c(r6c r6cVar, Context context) {
        super(context);
        this.W = r6cVar;
        this.V = new zm3((byte) 7);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = gl.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        jsa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = gl.P;
        rectF.set((getWidth() - M) - gl.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
