package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class jgb extends FrameLayout {
    public final Paint a;
    public final um b;
    public final hvb c;
    public final mgb d;

    public jgb(mgb mgbVar, Context context, hvb hvbVar) {
        super(context);
        this.d = mgbVar;
        this.c = hvbVar;
        this.a = new Paint(1);
        this.b = new um(this, 0L, 350L, j63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v0 = lvb.v0(lvb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        mgb mgbVar = this.d;
        float max = Math.max(0.0f, mgbVar.y0());
        if (max < pl.m) {
            z = true;
        } else {
            z = false;
        }
        um umVar = this.b;
        float T1 = pl.T1(max, 0.0f, umVar.d(z));
        RectF rectF = pl.P;
        rectF.set(mgbVar.s0, T1, getWidth() - mgbVar.s0, pl.M(14.0f) + getHeight());
        float M = (1.0f - umVar.c) * pl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        mgbVar.m1.setTranslationY(Math.max(pl.M(8.0f) + pl.m, pl.M(14.0f) + T1));
        canvas.save();
        canvas.clipRect(mgbVar.s0, pl.M(14.0f) + pl.m, getWidth() - mgbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        mgb mgbVar = this.d;
        if (y < mgbVar.y0()) {
            mgbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
