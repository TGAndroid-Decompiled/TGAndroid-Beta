package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class q32 extends View implements bwb {
    public final hua a;
    public final Paint b;
    public float c;
    public zxa d;
    public final ewb e;

    public q32(Context context, ewb ewbVar) {
        super(context);
        hua huaVar = new hua(new p32((byte) 0), new p32((byte) 1));
        huaVar.c = 100.0f;
        this.a = huaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = ewbVar;
        paint.setColor(jwb.w0(jwb.Di, ewbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(2.0f));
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
        zxa zxaVar = new zxa(this, this.a);
        aya ayaVar = new aya();
        ayaVar.b(400.0f);
        ayaVar.a(1.0f);
        zxaVar.m = ayaVar;
        this.d = zxaVar;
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
        zxa zxaVar = this.d;
        if (zxaVar == null) {
            setLoadProgress(f);
            return;
        }
        zxaVar.m.i = f * 100.0f;
        zxaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(jwb.w0(jwb.Di, this.e));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
