package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class j1b extends de0 {
    public yra H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public j1b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = b00.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        j1b j1bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        yra yraVar = this.H;
        if (yraVar == null) {
            yraVar = yra.e(this);
            this.H = yraVar;
        }
        if (yraVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, gl.M(24.0f), gl.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            j1bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, j1bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            j1bVar = this;
            canvas2 = canvas;
        }
        int width = j1bVar.getWidth();
        Drawable drawable = j1bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (j1bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + j1bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + j1bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        yra yraVar = this.H;
        if (yraVar != null) {
            yraVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        yra yraVar = this.H;
        if (yraVar != null) {
            yraVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
