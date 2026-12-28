package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class j32 extends View implements tie {
    public final eua a;
    public final Paint b;
    public float c;
    public xxa d;
    public final wie e;

    public j32(Context context, wie wieVar) {
        super(context);
        eua euaVar = new eua(new zx1((byte) 3), new zx1((byte) 4));
        euaVar.c = 100.0f;
        this.a = euaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = wieVar;
        paint.setColor(aje.u0(aje.xi, wieVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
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
        xxa xxaVar = new xxa(this, this.a);
        yxa yxaVar = new yxa();
        yxaVar.b(400.0f);
        yxaVar.a(1.0f);
        xxaVar.m = yxaVar;
        this.d = xxaVar;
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
        xxa xxaVar = this.d;
        if (xxaVar == null) {
            setLoadProgress(f);
            return;
        }
        xxaVar.m.i = f * 100.0f;
        xxaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(aje.u0(aje.xi, this.e));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
