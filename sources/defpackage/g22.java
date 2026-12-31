package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class g22 extends View implements tue {
    public final hpa a;
    public final Paint b;
    public float c;
    public ata d;
    public final wue e;

    public g22(Context context, wue wueVar) {
        super(context);
        hpa hpaVar = new hpa(new zw1((byte) 3), new zw1((byte) 4));
        hpaVar.c = 100.0f;
        this.a = hpaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = wueVar;
        paint.setColor(ave.u0(ave.xi, wueVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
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
        ata ataVar = new ata(this, this.a);
        bta btaVar = new bta();
        btaVar.b(400.0f);
        btaVar.a(1.0f);
        ataVar.m = btaVar;
        this.d = ataVar;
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
        ata ataVar = this.d;
        if (ataVar == null) {
            setLoadProgress(f);
            return;
        }
        ataVar.m.i = f * 100.0f;
        ataVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(ave.u0(ave.xi, this.e));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
