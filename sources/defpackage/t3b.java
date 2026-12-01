package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class t3b extends ne0 {
    public kua H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public t3b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = m00.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        t3b t3bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        kua kuaVar = this.H;
        if (kuaVar == null) {
            kuaVar = kua.e(this);
            this.H = kuaVar;
        }
        if (kuaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, gl.M(24.0f), gl.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            t3bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, t3bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            t3bVar = this;
            canvas2 = canvas;
        }
        int width = t3bVar.getWidth();
        Drawable drawable = t3bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (t3bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + t3bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + t3bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        kua kuaVar = this.H;
        if (kuaVar != null) {
            kuaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        kua kuaVar = this.H;
        if (kuaVar != null) {
            kuaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
