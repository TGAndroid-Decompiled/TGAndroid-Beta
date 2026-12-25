package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class m52 extends View implements w6c {
    public final n4b a;
    public final Paint b;
    public float c;
    public h8b d;
    public final z6c e;

    public m52(Context context, z6c z6cVar) {
        super(context);
        n4b n4bVar = new n4b(new zz1((byte) 3), new zz1((byte) 4));
        n4bVar.c = 100.0f;
        this.a = n4bVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = z6cVar;
        paint.setColor(d7c.u0(d7c.xi, z6cVar));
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
        h8b h8bVar = new h8b(this, this.a);
        i8b i8bVar = new i8b();
        i8bVar.b(400.0f);
        i8bVar.a(1.0f);
        h8bVar.m = i8bVar;
        this.d = h8bVar;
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
        h8b h8bVar = this.d;
        if (h8bVar == null) {
            setLoadProgress(f);
            return;
        }
        h8bVar.m.i = f * 100.0f;
        h8bVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(d7c.u0(d7c.xi, this.e));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
