package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class khb extends yg0 {
    public y7b K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public khb(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = y50.e(context2, 2131231620);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        khb khbVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        y7b y7bVar = this.K;
        if (y7bVar == null) {
            y7bVar = y7b.e(this);
            this.K = y7bVar;
        }
        if (y7bVar != null) {
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.L.rewind();
            this.L.addRoundRect(rectF, cn.M(24.0f), cn.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            khbVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, khbVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            khbVar = this;
            canvas2 = canvas;
        }
        int width = khbVar.getWidth();
        Drawable drawable = khbVar.N;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (khbVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + khbVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + khbVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        y7b y7bVar = this.K;
        if (y7bVar != null) {
            y7bVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        y7b y7bVar = this.K;
        if (y7bVar != null) {
            y7bVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
