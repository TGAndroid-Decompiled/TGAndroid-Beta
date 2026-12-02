package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class n4b extends af0 {
    public eva H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public n4b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = z00.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        n4b n4bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        eva evaVar = this.H;
        if (evaVar == null) {
            evaVar = eva.e(this);
            this.H = evaVar;
        }
        if (evaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, ol.M(24.0f), ol.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            n4bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, n4bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            n4bVar = this;
            canvas2 = canvas;
        }
        int width = n4bVar.getWidth();
        Drawable drawable = n4bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (n4bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + n4bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + n4bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        eva evaVar = this.H;
        if (evaVar != null) {
            evaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        eva evaVar = this.H;
        if (evaVar != null) {
            evaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
