package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class t8b extends mf0 {
    public eza H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public t8b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = o40.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        t8b t8bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        eza ezaVar = this.H;
        if (ezaVar == null) {
            ezaVar = eza.e(this);
            this.H = ezaVar;
        }
        if (ezaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, bm.M(24.0f), bm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            t8bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, t8bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            t8bVar = this;
            canvas2 = canvas;
        }
        int width = t8bVar.getWidth();
        Drawable drawable = t8bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (t8bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + t8bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + t8bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        eza ezaVar = this.H;
        if (ezaVar != null) {
            ezaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        eza ezaVar = this.H;
        if (ezaVar != null) {
            ezaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
