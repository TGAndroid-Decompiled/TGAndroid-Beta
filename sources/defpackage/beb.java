package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class beb extends FrameLayout {
    public final Paint a;
    public final lm b;
    public final ysb c;
    public final eeb d;

    public beb(eeb eebVar, Context context, ysb ysbVar) {
        super(context);
        this.d = eebVar;
        this.c = ysbVar;
        this.a = new Paint(1);
        this.b = new lm(this, 0L, 350L, q53.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v0 = ctb.v0(ctb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        eeb eebVar = this.d;
        float max = Math.max(0.0f, eebVar.y0());
        if (max < gl.m) {
            z = true;
        } else {
            z = false;
        }
        lm lmVar = this.b;
        float S1 = gl.S1(max, 0.0f, lmVar.d(z));
        RectF rectF = gl.P;
        rectF.set(eebVar.s0, S1, getWidth() - eebVar.s0, gl.M(14.0f) + getHeight());
        float M = (1.0f - lmVar.c) * gl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        eebVar.m1.setTranslationY(Math.max(gl.M(8.0f) + gl.m, gl.M(14.0f) + S1));
        canvas.save();
        canvas.clipRect(eebVar.s0, gl.M(14.0f) + gl.m, getWidth() - eebVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        eeb eebVar = this.d;
        if (y < eebVar.y0()) {
            eebVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
