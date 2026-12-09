package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class nhb extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final iwb c;
    public final qhb d;

    public nhb(qhb qhbVar, Context context, iwb iwbVar) {
        super(context);
        this.d = qhbVar;
        this.c = iwbVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, t63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int w0 = nwb.w0(nwb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(w0);
        qhb qhbVar = this.d;
        float max = Math.max(0.0f, qhbVar.y0());
        if (max < bm.m) {
            z = true;
        } else {
            z = false;
        }
        gn gnVar = this.b;
        float U1 = bm.U1(max, 0.0f, gnVar.d(z));
        RectF rectF = bm.P;
        rectF.set(qhbVar.s0, U1, getWidth() - qhbVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        qhbVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(qhbVar.s0, bm.M(14.0f) + bm.m, getWidth() - qhbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        qhb qhbVar = this.d;
        if (y < qhbVar.y0()) {
            qhbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
