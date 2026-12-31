package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class f10 extends FrameLayout {
    public final byte a;
    public final float b;

    public f10(Context context, float f, byte b) {
        super(context);
        this.a = b;
        this.b = f;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        float f = this.b;
        switch (b) {
            case 0:
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getWidth() * f, getHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            default:
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getWidth() * f, getHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
        }
    }
}
