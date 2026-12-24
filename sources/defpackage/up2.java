package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class up2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final k0c e;

    public up2(Context context, k0c k0cVar) {
        super(context);
        this.e = k0cVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(p0c.u0(p0c.X5, k0cVar));
        paint3.setColor(p0c.u0(p0c.fk, k0cVar));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = p0c.X5;
        k0c k0cVar = this.e;
        int u0 = p0c.u0(i, k0cVar);
        Paint paint = this.a;
        paint.setColor(u0);
        int u02 = p0c.u0(p0c.fk, k0cVar);
        Paint paint2 = this.c;
        paint2.setColor(u02);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(bm.M(1.33f), bm.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(bm.O(4.67f), bm.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
