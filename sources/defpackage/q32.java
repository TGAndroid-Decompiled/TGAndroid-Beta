package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class q32 extends View implements kvb {
    public final qta a;
    public final Paint b;
    public float c;
    public jxa d;
    public final nvb e;

    public q32(Context context, nvb nvbVar) {
        super(context);
        qta qtaVar = new qta(new p32((byte) 0), new p32((byte) 1));
        qtaVar.c = 100.0f;
        this.a = qtaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = nvbVar;
        paint.setColor(svb.w0(svb.Di, nvbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(2.0f));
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
        jxa jxaVar = new jxa(this, this.a);
        kxa kxaVar = new kxa();
        kxaVar.b(400.0f);
        kxaVar.a(1.0f);
        jxaVar.m = kxaVar;
        this.d = jxaVar;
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
        jxa jxaVar = this.d;
        if (jxaVar == null) {
            setLoadProgress(f);
            return;
        }
        jxaVar.m.i = f * 100.0f;
        jxaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(svb.w0(svb.Di, this.e));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
