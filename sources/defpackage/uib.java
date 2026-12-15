package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class uib extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final rxb c;
    public final xib d;

    public uib(xib xibVar, Context context, rxb rxbVar) {
        super(context);
        this.d = xibVar;
        this.c = rxbVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, f73.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int u0 = vxb.u0(vxb.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        xib xibVar = this.d;
        float max = Math.max(0.0f, xibVar.y0());
        if (max < bm.m) {
            z = true;
        } else {
            z = false;
        }
        gn gnVar = this.b;
        float U1 = bm.U1(max, 0.0f, gnVar.d(z));
        RectF rectF = bm.P;
        rectF.set(xibVar.s0, U1, getWidth() - xibVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        xibVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(xibVar.s0, bm.M(14.0f) + bm.m, getWidth() - xibVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        xib xibVar = this.d;
        if (y < xibVar.y0()) {
            xibVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
