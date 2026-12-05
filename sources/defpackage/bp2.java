package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class bp2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final hvb e;

    public bp2(Context context, hvb hvbVar) {
        super(context);
        this.e = hvbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(lvb.v0(lvb.d6, hvbVar));
        paint3.setColor(lvb.v0(lvb.nk, hvbVar));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = lvb.d6;
        hvb hvbVar = this.e;
        int v0 = lvb.v0(i, hvbVar);
        Paint paint = this.a;
        paint.setColor(v0);
        int v02 = lvb.v0(lvb.nk, hvbVar);
        Paint paint2 = this.c;
        paint2.setColor(v02);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(pl.M(1.33f), pl.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(pl.O(4.67f), pl.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
