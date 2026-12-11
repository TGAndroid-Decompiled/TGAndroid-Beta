package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class ihb extends FrameLayout {
    public final Paint a;
    public final fn b;
    public final ewb c;
    public final lhb d;

    public ihb(lhb lhbVar, Context context, ewb ewbVar) {
        super(context);
        this.d = lhbVar;
        this.c = ewbVar;
        this.a = new Paint(1);
        this.b = new fn(this, 0L, 350L, r63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int w0 = jwb.w0(jwb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(w0);
        lhb lhbVar = this.d;
        float max = Math.max(0.0f, lhbVar.y0());
        if (max < am.m) {
            z = true;
        } else {
            z = false;
        }
        fn fnVar = this.b;
        float U1 = am.U1(max, 0.0f, fnVar.d(z));
        RectF rectF = am.P;
        rectF.set(lhbVar.s0, U1, getWidth() - lhbVar.s0, am.M(14.0f) + getHeight());
        float M = (1.0f - fnVar.c) * am.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        lhbVar.m1.setTranslationY(Math.max(am.M(8.0f) + am.m, am.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(lhbVar.s0, am.M(14.0f) + am.m, getWidth() - lhbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        lhb lhbVar = this.d;
        if (y < lhbVar.y0()) {
            lhbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
