package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class fp2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final nvb e;

    public fp2(Context context, nvb nvbVar) {
        super(context);
        this.e = nvbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(svb.w0(svb.d6, nvbVar));
        paint3.setColor(svb.w0(svb.lk, nvbVar));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = svb.d6;
        nvb nvbVar = this.e;
        int w0 = svb.w0(i, nvbVar);
        Paint paint = this.a;
        paint.setColor(w0);
        int w02 = svb.w0(svb.lk, nvbVar);
        Paint paint2 = this.c;
        paint2.setColor(w02);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(ul.M(1.33f), ul.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(ul.O(4.67f), ul.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
