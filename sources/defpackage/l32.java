package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class l32 extends View implements evb {
    public final dta a;
    public final Paint b;
    public float c;
    public axa d;
    public final hvb e;

    public l32(Context context, hvb hvbVar) {
        super(context);
        dta dtaVar = new dta(new k32((byte) 0), new k32((byte) 1));
        dtaVar.c = 100.0f;
        this.a = dtaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = hvbVar;
        paint.setColor(lvb.v0(lvb.Fi, hvbVar));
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
        axa axaVar = new axa(this, this.a);
        bxa bxaVar = new bxa();
        bxaVar.b(400.0f);
        bxaVar.a(1.0f);
        axaVar.m = bxaVar;
        this.d = axaVar;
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
        axa axaVar = this.d;
        if (axaVar == null) {
            setLoadProgress(f);
            return;
        }
        axaVar.m.i = f * 100.0f;
        axaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(lvb.v0(lvb.Fi, this.e));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
