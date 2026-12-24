package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class mab extends mf0 {
    public c1b H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public mab(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = o40.e(context2, 2131231619);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mab mabVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        c1b c1bVar = this.H;
        if (c1bVar == null) {
            c1bVar = c1b.e(this);
            this.H = c1bVar;
        }
        if (c1bVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, bm.M(24.0f), bm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            mabVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, mabVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            mabVar = this;
            canvas2 = canvas;
        }
        int width = mabVar.getWidth();
        Drawable drawable = mabVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (mabVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + mabVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + mabVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        c1b c1bVar = this.H;
        if (c1bVar != null) {
            c1bVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        c1b c1bVar = this.H;
        if (c1bVar != null) {
            c1bVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
