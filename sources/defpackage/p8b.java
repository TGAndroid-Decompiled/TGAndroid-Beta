package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class p8b extends mf0 {
    public bza H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public p8b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = o40.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        p8b p8bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        bza bzaVar = this.H;
        if (bzaVar == null) {
            bzaVar = bza.e(this);
            this.H = bzaVar;
        }
        if (bzaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, bm.M(24.0f), bm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            p8bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, p8bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            p8bVar = this;
            canvas2 = canvas;
        }
        int width = p8bVar.getWidth();
        Drawable drawable = p8bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (p8bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + p8bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + p8bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        bza bzaVar = this.H;
        if (bzaVar != null) {
            bzaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        bza bzaVar = this.H;
        if (bzaVar != null) {
            bzaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
