package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class elb extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final k0c c;
    public final hlb d;

    public elb(hlb hlbVar, Context context, k0c k0cVar) {
        super(context);
        this.d = hlbVar;
        this.c = k0cVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, a73.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int u0 = p0c.u0(p0c.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        hlb hlbVar = this.d;
        float max = Math.max(0.0f, hlbVar.z0());
        if (max < bm.m) {
            z = true;
        } else {
            z = false;
        }
        gn gnVar = this.b;
        float V1 = bm.V1(max, 0.0f, gnVar.e(z));
        RectF rectF = bm.P;
        rectF.set(hlbVar.s0, V1, getWidth() - hlbVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        hlbVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + V1));
        canvas.save();
        canvas.clipRect(hlbVar.s0, bm.M(14.0f) + bm.m, getWidth() - hlbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        hlb hlbVar = this.d;
        if (y < hlbVar.z0()) {
            hlbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
