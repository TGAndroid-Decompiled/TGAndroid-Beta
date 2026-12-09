package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class e7b extends lf0 {
    public vxa H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public e7b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = k10.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        e7b e7bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        vxa vxaVar = this.H;
        if (vxaVar == null) {
            vxaVar = vxa.e(this);
            this.H = vxaVar;
        }
        if (vxaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, bm.M(24.0f), bm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            e7bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, e7bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            e7bVar = this;
            canvas2 = canvas;
        }
        int width = e7bVar.getWidth();
        Drawable drawable = e7bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (e7bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + e7bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + e7bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        vxa vxaVar = this.H;
        if (vxaVar != null) {
            vxaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        vxa vxaVar = this.H;
        if (vxaVar != null) {
            vxaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
