package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class mgb extends xf0 {
    public a7b K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public mgb(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = y40.e(context2, 2131231619);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mgb mgbVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        a7b a7bVar = this.K;
        if (a7bVar == null) {
            a7bVar = a7b.e(this);
            this.K = a7bVar;
        }
        if (a7bVar != null) {
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.L.rewind();
            this.L.addRoundRect(rectF, cm.M(24.0f), cm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            mgbVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, mgbVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            mgbVar = this;
            canvas2 = canvas;
        }
        int width = mgbVar.getWidth();
        Drawable drawable = mgbVar.N;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (mgbVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + mgbVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + mgbVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        a7b a7bVar = this.K;
        if (a7bVar != null) {
            a7bVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        a7b a7bVar = this.K;
        if (a7bVar != null) {
            a7bVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
