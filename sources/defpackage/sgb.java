package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class sgb extends FrameLayout {
    public final Paint a;
    public final zm b;
    public final nvb c;
    public final vgb d;

    public sgb(vgb vgbVar, Context context, nvb nvbVar) {
        super(context);
        this.d = vgbVar;
        this.c = nvbVar;
        this.a = new Paint(1);
        this.b = new zm(this, 0L, 350L, n63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int w0 = svb.w0(svb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(w0);
        vgb vgbVar = this.d;
        float max = Math.max(0.0f, vgbVar.y0());
        if (max < ul.m) {
            z = true;
        } else {
            z = false;
        }
        zm zmVar = this.b;
        float T1 = ul.T1(max, 0.0f, zmVar.d(z));
        RectF rectF = ul.P;
        rectF.set(vgbVar.s0, T1, getWidth() - vgbVar.s0, ul.M(14.0f) + getHeight());
        float M = (1.0f - zmVar.c) * ul.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        vgbVar.m1.setTranslationY(Math.max(ul.M(8.0f) + ul.m, ul.M(14.0f) + T1));
        canvas.save();
        canvas.clipRect(vgbVar.s0, ul.M(14.0f) + ul.m, getWidth() - vgbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        vgb vgbVar = this.d;
        if (y < vgbVar.y0()) {
            vgbVar.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
