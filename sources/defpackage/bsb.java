package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class bsb extends FrameLayout {
    public final Paint a;
    public final io b;
    public final z6c c;
    public final esb d;

    public bsb(esb esbVar, Context context, z6c z6cVar) {
        super(context);
        this.d = esbVar;
        this.c = z6cVar;
        this.a = new Paint(1);
        this.b = new io(this, 0L, 350L, k93.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int u0 = d7c.u0(d7c.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        esb esbVar = this.d;
        float max = Math.max(0.0f, esbVar.z0());
        if (max < cn.m) {
            z = true;
        } else {
            z = false;
        }
        io ioVar = this.b;
        float V1 = cn.V1(max, 0.0f, ioVar.e(z));
        RectF rectF = cn.P;
        rectF.set(esbVar.v0, V1, getWidth() - esbVar.v0, cn.M(14.0f) + getHeight());
        float M = (1.0f - ioVar.c) * cn.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        esbVar.p1.setTranslationY(Math.max(cn.M(8.0f) + cn.m, cn.M(14.0f) + V1));
        canvas.save();
        canvas.clipRect(esbVar.v0, cn.M(14.0f) + cn.m, getWidth() - esbVar.v0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        esb esbVar = this.d;
        if (y < esbVar.z0()) {
            esbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
