package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class q3b extends ne0 {
    public hua H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public q3b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = m00.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        q3b q3bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        hua huaVar = this.H;
        if (huaVar == null) {
            huaVar = hua.e(this);
            this.H = huaVar;
        }
        if (huaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, gl.M(24.0f), gl.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            q3bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, q3bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            q3bVar = this;
            canvas2 = canvas;
        }
        int width = q3bVar.getWidth();
        Drawable drawable = q3bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (q3bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + q3bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + q3bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        hua huaVar = this.H;
        if (huaVar != null) {
            huaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        hua huaVar = this.H;
        if (huaVar != null) {
            huaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
