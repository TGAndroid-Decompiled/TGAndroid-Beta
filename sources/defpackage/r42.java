package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class r42 extends View implements c6c {
    public final q3b a;
    public final Paint b;
    public float c;
    public j7b d;
    public final f6c e;

    public r42(Context context, f6c f6cVar) {
        super(context);
        q3b q3bVar = new q3b(new dz1((byte) 3), new dz1((byte) 4));
        q3bVar.c = 100.0f;
        this.a = q3bVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = f6cVar;
        paint.setColor(j6c.u0(j6c.xi, f6cVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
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
        j7b j7bVar = new j7b(this, this.a);
        k7b k7bVar = new k7b();
        k7bVar.b(400.0f);
        k7bVar.a(1.0f);
        j7bVar.m = k7bVar;
        this.d = j7bVar;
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
        j7b j7bVar = this.d;
        if (j7bVar == null) {
            setLoadProgress(f);
            return;
        }
        j7bVar.m.i = f * 100.0f;
        j7bVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(j6c.u0(j6c.xi, this.e));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
