package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class sbb extends FrameLayout {
    public final Paint a;
    public final lm b;
    public final kqb c;
    public final vbb d;

    public sbb(vbb vbbVar, Context context, kqb kqbVar) {
        super(context);
        this.d = vbbVar;
        this.c = kqbVar;
        this.a = new Paint(1);
        this.b = new lm(this, 0L, 350L, t43.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v0 = pqb.v0(pqb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        vbb vbbVar = this.d;
        float max = Math.max(0.0f, vbbVar.E0());
        if (max < gl.m) {
            z = true;
        } else {
            z = false;
        }
        lm lmVar = this.b;
        float S1 = gl.S1(max, 0.0f, lmVar.d(z));
        RectF rectF = gl.P;
        rectF.set(vbbVar.u0, S1, getWidth() - vbbVar.u0, gl.M(14.0f) + getHeight());
        float M = (1.0f - lmVar.c) * gl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        vbbVar.q1.setTranslationY(Math.max(gl.M(8.0f) + gl.m, gl.M(14.0f) + S1));
        canvas.save();
        canvas.clipRect(vbbVar.u0, gl.M(14.0f) + gl.m, getWidth() - vbbVar.u0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        vbb vbbVar = this.d;
        if (y < vbbVar.E0()) {
            vbbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
