package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class kp2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final iwb e;

    public kp2(Context context, iwb iwbVar) {
        super(context);
        this.e = iwbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(nwb.w0(nwb.d6, iwbVar));
        paint3.setColor(nwb.w0(nwb.lk, iwbVar));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = nwb.d6;
        iwb iwbVar = this.e;
        int w0 = nwb.w0(i, iwbVar);
        Paint paint = this.a;
        paint.setColor(w0);
        int w02 = nwb.w0(nwb.lk, iwbVar);
        Paint paint2 = this.c;
        paint2.setColor(w02);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(bm.M(1.33f), bm.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(bm.O(4.67f), bm.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
