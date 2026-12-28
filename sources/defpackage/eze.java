package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class eze extends vxa {
    public final bl2 b0;
    public final hze c0;

    public eze(hze hzeVar, Context context) {
        super(context);
        this.c0 = hzeVar;
        this.b0 = new bl2((byte) 17);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = nm.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        zxa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = nm.P;
        rectF.set((getWidth() - M) - nm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
