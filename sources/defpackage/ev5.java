package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.r;
public final class ev5 extends iv5 {
    public ImageReceiver a;
    public float b;
    public final r c;

    public ev5(r rVar, Context context) {
        super(context);
        this.c = rVar;
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        r rVar = this.c;
        FrameLayout frameLayout = rVar.y;
        mv9 mv9Var = rVar.x;
        dv5 dv5Var = rVar.E;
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
        canvas.translate(dv5Var.getLeft() + frameLayout.getLeft() + mv9Var.getLeft(), dv5Var.getTop() + frameLayout.getTop() + mv9Var.getTop());
        if (this.a.N0 != dv5Var.getWidth()) {
            float width = dv5Var.getWidth() / this.a.N0;
            canvas.scale(width, width);
        }
        ImageReceiver imageReceiver = this.a;
        canvas.translate(-imageReceiver.L0, -imageReceiver.M0);
        float alpha = this.a.getAlpha();
        this.a.setAlpha(this.b);
        this.a.h(canvas, null);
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
