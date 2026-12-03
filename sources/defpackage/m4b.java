package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class m4b extends af0 {
    public dva H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public m4b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = z00.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        m4b m4bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        dva dvaVar = this.H;
        if (dvaVar == null) {
            dvaVar = dva.e(this);
            this.H = dvaVar;
        }
        if (dvaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, ol.M(24.0f), ol.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            m4bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, m4bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            m4bVar = this;
            canvas2 = canvas;
        }
        int width = m4bVar.getWidth();
        Drawable drawable = m4bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (m4bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + m4bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + m4bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        dva dvaVar = this.H;
        if (dvaVar != null) {
            dvaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        dva dvaVar = this.H;
        if (dvaVar != null) {
            dvaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
