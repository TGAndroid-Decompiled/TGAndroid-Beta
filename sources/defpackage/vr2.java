package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class vr2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final krd e;

    public vr2(Context context, krd krdVar) {
        super(context);
        this.e = krdVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(ord.u0(ord.X5, krdVar));
        paint3.setColor(ord.u0(ord.fk, krdVar));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = ord.X5;
        krd krdVar = this.e;
        int u0 = ord.u0(i, krdVar);
        Paint paint = this.a;
        paint.setColor(u0);
        int u02 = ord.u0(ord.fk, krdVar);
        Paint paint2 = this.c;
        paint2.setColor(u02);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(an.M(1.33f), an.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(an.O(4.67f), an.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
