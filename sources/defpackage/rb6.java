package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class rb6 extends LinearLayout {
    public s3b a;
    final Path b;
    public final Paint c;
    public long d;
    public final mm e;
    public final ub6 f;

    public rb6(ub6 ub6Var, Context context) {
        super(context);
        this.f = ub6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new mm(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, hl.M(13.0f), hl.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        ub6 ub6Var = this.f;
        wb6 wb6Var = ub6Var.f;
        if (wb6Var != null) {
            int b = gi5.b(wb6Var.a, wb6Var.b(), 3);
            wb6 wb6Var2 = ub6Var.f;
            int b2 = gi5.b(wb6Var2.a, wb6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            wb6 wb6Var3 = ub6Var.f;
            int i = (j > wb6Var3.b ? 1 : (j == wb6Var3.b ? 0 : -1));
            mm mmVar = this.e;
            if (i != 0) {
                mmVar.e(true, wb6Var3.a());
            }
            float e = mmVar.e(false, ub6Var.f.a());
            this.d = ub6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        s3b s3bVar = this.a;
        if (s3bVar == null) {
            s3bVar = new s3b(1, 250);
            this.a = s3bVar;
        }
        s3bVar.f(0, 0, getWidth(), getHeight());
        s3b s3bVar2 = this.a;
        s3bVar2.h = 30.0f;
        s3bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
