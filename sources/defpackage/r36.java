package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.s;
public final class r36 extends v36 {
    public ImageReceiver a;
    public float b;
    public final s c;

    public r36(s sVar, Context context) {
        super(context);
        this.c = sVar;
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        s sVar = this.c;
        me meVar = sVar.H;
        i6a i6aVar = sVar.y;
        p36 p36Var = sVar.I;
        super.dispatchDraw(canvas);
        if (this.a == null) {
            return;
        }
        float f = this.b;
        if (f < 1.0f) {
            this.b = Math.min(1.0f, f + 0.064f);
            invalidate();
        }
        canvas.save();
        canvas.translate(p36Var.getLeft() + meVar.getLeft() + i6aVar.getLeft(), p36Var.getTop() + meVar.getTop() + i6aVar.getTop());
        if (this.a.Q0 != p36Var.getWidth()) {
            float width = p36Var.getWidth() / this.a.Q0;
            canvas.scale(width, width);
        }
        ImageReceiver imageReceiver = this.a;
        canvas.translate(-imageReceiver.O0, -imageReceiver.P0);
        float alpha = this.a.getAlpha();
        this.a.setAlpha(this.b);
        this.a.g(canvas);
        this.a.setAlpha(alpha);
        canvas.restore();
    }

    @Override
    public final void setImageReceiver(ImageReceiver imageReceiver) {
        if (this.a == null) {
            this.b = 0.0f;
        }
        this.a = imageReceiver;
        invalidate();
    }
}
