package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class dib extends vg0 {
    public q8b K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public dib(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = w50.e(context2, 2131231620);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dib dibVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        q8b q8bVar = this.K;
        if (q8bVar == null) {
            q8bVar = q8b.e(this);
            this.K = q8bVar;
        }
        if (q8bVar != null) {
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.L.rewind();
            this.L.addRoundRect(rectF, an.M(24.0f), an.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            dibVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, dibVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            dibVar = this;
            canvas2 = canvas;
        }
        int width = dibVar.getWidth();
        Drawable drawable = dibVar.N;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (dibVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + dibVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + dibVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        q8b q8bVar = this.K;
        if (q8bVar != null) {
            q8bVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        q8b q8bVar = this.K;
        if (q8bVar != null) {
            q8bVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
