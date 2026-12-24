package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class jib extends yg0 {
    public x8b K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public jib(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = y50.e(context2, 2131231620);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        jib jibVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        x8b x8bVar = this.K;
        if (x8bVar == null) {
            x8bVar = x8b.e(this);
            this.K = x8bVar;
        }
        if (x8bVar != null) {
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.L.rewind();
            this.L.addRoundRect(rectF, cn.M(24.0f), cn.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            jibVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, jibVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            jibVar = this;
            canvas2 = canvas;
        }
        int width = jibVar.getWidth();
        Drawable drawable = jibVar.N;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (jibVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + jibVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + jibVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        x8b x8bVar = this.K;
        if (x8bVar != null) {
            x8bVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        x8b x8bVar = this.K;
        if (x8bVar != null) {
            x8bVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
