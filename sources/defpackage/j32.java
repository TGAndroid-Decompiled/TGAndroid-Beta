package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class j32 extends View implements h0c {
    public final uxa a;
    public final Paint b;
    public float c;
    public l1b d;
    public final k0c e;

    public j32(Context context, k0c k0cVar) {
        super(context);
        uxa uxaVar = new uxa(new i32((byte) 0), new i32((byte) 1));
        uxaVar.c = 100.0f;
        this.a = uxaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = k0cVar;
        paint.setColor(p0c.u0(p0c.xi, k0cVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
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
        l1b l1bVar = new l1b(this, this.a);
        m1b m1bVar = new m1b();
        m1bVar.b(400.0f);
        m1bVar.a(1.0f);
        l1bVar.m = m1bVar;
        this.d = l1bVar;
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
        l1b l1bVar = this.d;
        if (l1bVar == null) {
            setLoadProgress(f);
            return;
        }
        l1bVar.m.i = f * 100.0f;
        l1bVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(p0c.u0(p0c.xi, this.e));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
