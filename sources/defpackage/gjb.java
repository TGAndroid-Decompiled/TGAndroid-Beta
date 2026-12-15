package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class gjb extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final cyb c;
    public final jjb d;

    public gjb(jjb jjbVar, Context context, cyb cybVar) {
        super(context);
        this.d = jjbVar;
        this.c = cybVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, f73.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int u0 = gyb.u0(gyb.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        jjb jjbVar = this.d;
        float max = Math.max(0.0f, jjbVar.y0());
        if (max < bm.m) {
            z = true;
        } else {
            z = false;
        }
        gn gnVar = this.b;
        float U1 = bm.U1(max, 0.0f, gnVar.d(z));
        RectF rectF = bm.P;
        rectF.set(jjbVar.s0, U1, getWidth() - jjbVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        jjbVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(jjbVar.s0, bm.M(14.0f) + bm.m, getWidth() - jjbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        jjb jjbVar = this.d;
        if (y < jjbVar.y0()) {
            jjbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
