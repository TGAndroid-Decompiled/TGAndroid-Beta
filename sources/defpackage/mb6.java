package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class mb6 extends LinearLayout {
    public s3b a;
    Path b;
    public final qb6 c;

    public mb6(qb6 qb6Var, Context context) {
        super(context);
        this.c = qb6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, hl.M(13.0f), hl.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            s3b s3bVar = this.a;
            if (s3bVar == null) {
                s3bVar = new s3b(1, 250);
                this.a = s3bVar;
            }
            s3bVar.f(0, 0, getWidth(), getHeight());
            s3b s3bVar2 = this.a;
            s3bVar2.h = 30.0f;
            s3bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
