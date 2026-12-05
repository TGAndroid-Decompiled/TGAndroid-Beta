package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class od6 extends LinearLayout {
    public e7b a;
    Path b;
    public final td6 c;

    public od6(td6 td6Var, Context context) {
        super(context);
        this.c = td6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            e7b e7bVar = this.a;
            if (e7bVar == null) {
                e7bVar = new e7b(1, 250);
                this.a = e7bVar;
            }
            e7bVar.f(0, 0, getWidth(), getHeight());
            e7b e7bVar2 = this.a;
            e7bVar2.h = 30.0f;
            e7bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
