package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class ceb extends FrameLayout {
    public final Paint a;
    public final lm b;
    public final atb c;
    public final feb d;

    public ceb(feb febVar, Context context, atb atbVar) {
        super(context);
        this.d = febVar;
        this.c = atbVar;
        this.a = new Paint(1);
        this.b = new lm(this, 0L, 350L, q53.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v0 = etb.v0(etb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        feb febVar = this.d;
        float max = Math.max(0.0f, febVar.y0());
        if (max < gl.m) {
            z = true;
        } else {
            z = false;
        }
        lm lmVar = this.b;
        float S1 = gl.S1(max, 0.0f, lmVar.d(z));
        RectF rectF = gl.P;
        rectF.set(febVar.s0, S1, getWidth() - febVar.s0, gl.M(14.0f) + getHeight());
        float M = (1.0f - lmVar.c) * gl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        febVar.m1.setTranslationY(Math.max(gl.M(8.0f) + gl.m, gl.M(14.0f) + S1));
        canvas.save();
        canvas.clipRect(febVar.s0, gl.M(14.0f) + gl.m, getWidth() - febVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        feb febVar = this.d;
        if (y < febVar.y0()) {
            febVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
