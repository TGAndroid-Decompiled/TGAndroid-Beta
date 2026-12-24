package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class hs0 extends po4 {
    public final Paint V;
    public final ls0 W;

    public hs0(ls0 ls0Var, Context context) {
        super(context, null);
        this.W = ls0Var;
        this.V = new Paint();
    }

    @Override
    public final int getColumnsCount() {
        return this.W.b;
    }

    @Override
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int u0 = p0c.u0(p0c.X5, this.W.G.c);
        Paint paint = this.V;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
