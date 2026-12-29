package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class hp2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final ule e;

    public hp2(Context context, ule uleVar) {
        super(context);
        this.e = uleVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(yle.u0(yle.X5, uleVar));
        paint3.setColor(yle.u0(yle.fk, uleVar));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = yle.X5;
        ule uleVar = this.e;
        int u0 = yle.u0(i, uleVar);
        Paint paint = this.a;
        paint.setColor(u0);
        int u02 = yle.u0(yle.fk, uleVar);
        Paint paint2 = this.c;
        paint2.setColor(u02);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(nm.M(1.33f), nm.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(nm.O(4.67f), nm.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
