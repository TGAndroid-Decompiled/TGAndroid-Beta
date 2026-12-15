package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class m3b extends View {
    public final Paint a;
    public final gn b;
    public final gn c;
    public float d;
    public float e;

    public m3b(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        afa afaVar = new afa(this, (byte) 24);
        f73 f73Var = f73.h;
        this.b = new gn(afaVar, 420L, f73Var, 0);
        this.c = new gn(new afa(this, (byte) 24), 420L, f73Var, 0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = false;
        float e = this.b.e(false, this.d);
        if (this.d > 0.0f) {
            z = true;
        }
        float d = this.c.d(z);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = this.e;
        RectF rectF = bm.P;
        rectF.set(width - f, height - f, width + f, height + f);
        int p1 = eyb.p1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(p1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(eyb.p1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
