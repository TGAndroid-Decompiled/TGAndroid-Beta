package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class oz0 extends FrameLayout implements b01 {
    public final b01 a;

    public oz0(b01 b01Var) {
        super(b01Var.getContext());
        this.a = b01Var;
    }

    @Override
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
