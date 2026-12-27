package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class h8e extends x8b {
    public final t63 b0;
    public final k8e c0;

    public h8e(k8e k8eVar, Context context) {
        super(context);
        this.c0 = k8eVar;
        this.b0 = new t63((byte) 13);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = an.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        b9b.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = an.P;
        rectF.set((getWidth() - M) - an.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
