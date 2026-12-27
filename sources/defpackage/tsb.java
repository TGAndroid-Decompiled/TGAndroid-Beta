package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class tsb extends FrameLayout {
    public final Paint a;
    public final go b;
    public final krd c;
    public final wsb d;

    public tsb(wsb wsbVar, Context context, krd krdVar) {
        super(context);
        this.d = wsbVar;
        this.c = krdVar;
        this.a = new Paint(1);
        this.b = new go(this, 0L, 350L, d93.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int u0 = ord.u0(ord.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        wsb wsbVar = this.d;
        float max = Math.max(0.0f, wsbVar.z0());
        if (max < an.m) {
            z = true;
        } else {
            z = false;
        }
        go goVar = this.b;
        float V1 = an.V1(max, 0.0f, goVar.e(z));
        RectF rectF = an.P;
        rectF.set(wsbVar.v0, V1, getWidth() - wsbVar.v0, an.M(14.0f) + getHeight());
        float M = (1.0f - goVar.c) * an.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        wsbVar.p1.setTranslationY(Math.max(an.M(8.0f) + an.m, an.M(14.0f) + V1));
        canvas.save();
        canvas.clipRect(wsbVar.v0, an.M(14.0f) + an.m, getWidth() - wsbVar.v0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        wsb wsbVar = this.d;
        if (y < wsbVar.z0()) {
            wsbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
