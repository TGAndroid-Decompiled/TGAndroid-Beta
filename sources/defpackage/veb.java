package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class veb extends FrameLayout {
    public final Paint a;
    public final tm b;
    public final stb c;
    public final yeb d;

    public veb(yeb yebVar, Context context, stb stbVar) {
        super(context);
        this.d = yebVar;
        this.c = stbVar;
        this.a = new Paint(1);
        this.b = new tm(this, 0L, 350L, j63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v0 = xtb.v0(xtb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        yeb yebVar = this.d;
        float max = Math.max(0.0f, yebVar.y0());
        if (max < ol.m) {
            z = true;
        } else {
            z = false;
        }
        tm tmVar = this.b;
        float S1 = ol.S1(max, 0.0f, tmVar.d(z));
        RectF rectF = ol.P;
        rectF.set(yebVar.s0, S1, getWidth() - yebVar.s0, ol.M(14.0f) + getHeight());
        float M = (1.0f - tmVar.c) * ol.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        yebVar.m1.setTranslationY(Math.max(ol.M(8.0f) + ol.m, ol.M(14.0f) + S1));
        canvas.save();
        canvas.clipRect(yebVar.s0, ol.M(14.0f) + ol.m, getWidth() - yebVar.s0, getHeight());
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
