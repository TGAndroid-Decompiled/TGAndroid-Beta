package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class s8b extends cg0 {
    public jza K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public s8b(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = h50.e(context2, 2131231620);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        s8b s8bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        jza jzaVar = this.K;
        if (jzaVar == null) {
            jzaVar = jza.e(this);
            this.K = jzaVar;
        }
        if (jzaVar != null) {
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.L.rewind();
            this.L.addRoundRect(rectF, nm.M(24.0f), nm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            s8bVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, s8bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            s8bVar = this;
            canvas2 = canvas;
        }
        int width = s8bVar.getWidth();
        Drawable drawable = s8bVar.N;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (s8bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + s8bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + s8bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        jza jzaVar = this.K;
        if (jzaVar != null) {
            jzaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        jza jzaVar = this.K;
        if (jzaVar != null) {
            jzaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
