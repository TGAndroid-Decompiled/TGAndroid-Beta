package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class a7b extends lf0 {
    public pxa H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public a7b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = j10.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a7b a7bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        pxa pxaVar = this.H;
        if (pxaVar == null) {
            pxaVar = pxa.e(this);
            this.H = pxaVar;
        }
        if (pxaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, am.M(24.0f), am.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            a7bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, a7bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            a7bVar = this;
            canvas2 = canvas;
        }
        int width = a7bVar.getWidth();
        Drawable drawable = a7bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (a7bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + a7bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + a7bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        pxa pxaVar = this.H;
        if (pxaVar != null) {
            pxaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        pxa pxaVar = this.H;
        if (pxaVar != null) {
            pxaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
