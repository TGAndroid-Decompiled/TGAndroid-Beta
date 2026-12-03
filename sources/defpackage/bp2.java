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
    public final stb e;

    public bp2(Context context, stb stbVar) {
        super(context);
        this.e = stbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(wtb.v0(wtb.d6, stbVar));
        paint3.setColor(wtb.v0(wtb.nk, stbVar));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = wtb.d6;
        stb stbVar = this.e;
        int v0 = wtb.v0(i, stbVar);
        Paint paint = this.a;
        paint.setColor(v0);
        int v02 = wtb.v0(wtb.nk, stbVar);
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
