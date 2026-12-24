package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class o52 extends View implements e8c {
    public final m5b a;
    public final Paint b;
    public float c;
    public g9b d;
    public final h8c e;

    public o52(Context context, h8c h8cVar) {
        super(context);
        m5b m5bVar = new m5b(new b02((byte) 3), new b02((byte) 4));
        m5bVar.c = 100.0f;
        this.a = m5bVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = h8cVar;
        paint.setColor(l8c.u0(l8c.xi, h8cVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.c > 0.0f) {
            Paint paint = this.b;
            float height = getHeight() - (paint.getStrokeWidth() / 2.0f);
            canvas.drawLine(0.0f, height, getWidth() * this.c, height, paint);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g9b g9bVar = new g9b(this, this.a);
        h9b h9bVar = new h9b();
        h9bVar.b(400.0f);
        h9bVar.a(1.0f);
        g9bVar.m = h9bVar;
        this.d = g9bVar;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.d();
        this.d = null;
    }

    public void setLoadProgress(float f) {
        this.c = f;
        invalidate();
    }

    public void setLoadProgressAnimated(float f) {
        g9b g9bVar = this.d;
        if (g9bVar == null) {
            setLoadProgress(f);
            return;
        }
        g9bVar.m.i = f * 100.0f;
        g9bVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(l8c.u0(l8c.xi, this.e));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
