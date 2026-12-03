package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class m32 extends View implements ptb {
    public final rra a;
    public final Paint b;
    public float c;
    public nva d;
    public final stb e;

    public m32(Context context, stb stbVar) {
        super(context);
        rra rraVar = new rra(new l32((byte) 0), new l32((byte) 1));
        rraVar.c = 100.0f;
        this.a = rraVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = stbVar;
        paint.setColor(wtb.v0(wtb.Fi, stbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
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
        nva nvaVar = new nva(this, this.a);
        ova ovaVar = new ova();
        ovaVar.b(400.0f);
        ovaVar.a(1.0f);
        nvaVar.m = ovaVar;
        this.d = nvaVar;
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
        nva nvaVar = this.d;
        if (nvaVar == null) {
            setLoadProgress(f);
            return;
        }
        nvaVar.m.i = f * 100.0f;
        nvaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(wtb.v0(wtb.Fi, this.e));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
