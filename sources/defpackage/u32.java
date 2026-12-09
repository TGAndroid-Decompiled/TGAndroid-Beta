package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class u32 extends View implements fwb {
    public final nua a;
    public final Paint b;
    public float c;
    public fya d;
    public final iwb e;

    public u32(Context context, iwb iwbVar) {
        super(context);
        nua nuaVar = new nua(new t32((byte) 0), new t32((byte) 1));
        nuaVar.c = 100.0f;
        this.a = nuaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = iwbVar;
        paint.setColor(nwb.w0(nwb.Di, iwbVar));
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
        fya fyaVar = new fya(this, this.a);
        gya gyaVar = new gya();
        gyaVar.b(400.0f);
        gyaVar.a(1.0f);
        fyaVar.m = gyaVar;
        this.d = fyaVar;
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
        fya fyaVar = this.d;
        if (fyaVar == null) {
            setLoadProgress(f);
            return;
        }
        fyaVar.m.i = f * 100.0f;
        fyaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(nwb.w0(nwb.Di, this.e));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
