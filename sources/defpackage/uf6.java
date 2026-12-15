package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class uf6 extends LinearLayout {
    public r9b a;
    Path b;
    public final yf6 c;

    public uf6(yf6 yf6Var, Context context) {
        super(context);
        this.c = yf6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            r9b r9bVar = this.a;
            if (r9bVar == null) {
                r9bVar = new r9b(1, 250);
                this.a = r9bVar;
            }
            r9bVar.f(0, 0, getWidth(), getHeight());
            r9b r9bVar2 = this.a;
            r9bVar2.h = 30.0f;
            r9bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
