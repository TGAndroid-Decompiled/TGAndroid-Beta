package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class p1b extends df0 {
    public hsa H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public p1b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = b10.e(context2, 2131231615);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        p1b p1bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        hsa hsaVar = this.H;
        if (hsaVar == null) {
            hsaVar = hsa.e(this);
            this.H = hsaVar;
        }
        if (hsaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, hm.L(24.0f), hm.L(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            p1bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, p1bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            p1bVar = this;
            canvas2 = canvas;
        }
        int width = p1bVar.getWidth();
        Drawable drawable = p1bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (p1bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + p1bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + p1bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        hsa hsaVar = this.H;
        if (hsaVar != null) {
            hsaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        hsa hsaVar = this.H;
        if (hsaVar != null) {
            hsaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
