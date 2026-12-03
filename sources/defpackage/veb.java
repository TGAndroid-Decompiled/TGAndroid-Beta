package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class veb extends FrameLayout {
    public final Paint a;
    public final um b;
    public final stb c;
    public final yeb d;

    public veb(yeb yebVar, Context context, stb stbVar) {
        super(context);
        this.d = yebVar;
        this.c = stbVar;
        this.a = new Paint(1);
        this.b = new um(this, 0L, 350L, k63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v0 = wtb.v0(wtb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        yeb yebVar = this.d;
        float max = Math.max(0.0f, yebVar.y0());
        if (max < pl.m) {
            z = true;
        } else {
            z = false;
        }
        um umVar = this.b;
        float T1 = pl.T1(max, 0.0f, umVar.d(z));
        RectF rectF = pl.P;
        rectF.set(yebVar.s0, T1, getWidth() - yebVar.s0, pl.M(14.0f) + getHeight());
        float M = (1.0f - umVar.c) * pl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        yebVar.m1.setTranslationY(Math.max(pl.M(8.0f) + pl.m, pl.M(14.0f) + T1));
        canvas.save();
        canvas.clipRect(yebVar.s0, pl.M(14.0f) + pl.m, getWidth() - yebVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        yeb yebVar = this.d;
        if (y < yebVar.y0()) {
            yebVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
