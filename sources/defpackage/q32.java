package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class q32 extends View implements zxb {
    public final vva a;
    public final Paint b;
    public float c;
    public pza d;
    public final cyb e;

    public q32(Context context, cyb cybVar) {
        super(context);
        vva vvaVar = new vva(new p32((byte) 0), new p32((byte) 1));
        vvaVar.c = 100.0f;
        this.a = vvaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = cybVar;
        paint.setColor(gyb.u0(gyb.xi, cybVar));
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
        pza pzaVar = new pza(this, this.a);
        qza qzaVar = new qza();
        qzaVar.b(400.0f);
        qzaVar.a(1.0f);
        pzaVar.m = qzaVar;
        this.d = pzaVar;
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
        pza pzaVar = this.d;
        if (pzaVar == null) {
            setLoadProgress(f);
            return;
        }
        pzaVar.m.i = f * 100.0f;
        pzaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(gyb.u0(gyb.xi, this.e));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
