package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class tn2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final wue e;

    public tn2(Context context, wue wueVar) {
        super(context);
        this.e = wueVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(ave.u0(ave.X5, wueVar));
        paint3.setColor(ave.u0(ave.fk, wueVar));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = ave.X5;
        wue wueVar = this.e;
        int u0 = ave.u0(i, wueVar);
        Paint paint = this.a;
        paint.setColor(u0);
        int u02 = ave.u0(ave.fk, wueVar);
        Paint paint2 = this.c;
        paint2.setColor(u02);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(pm.M(1.33f), pm.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(pm.O(4.67f), pm.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
