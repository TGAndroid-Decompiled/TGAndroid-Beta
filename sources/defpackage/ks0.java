package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class ks0 extends bo4 {
    public final Paint V;
    public final os0 W;

    public ks0(os0 os0Var, Context context) {
        super(context, null);
        this.W = os0Var;
        this.V = new Paint();
    }

    @Override
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = nwb.w0(nwb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(w0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
