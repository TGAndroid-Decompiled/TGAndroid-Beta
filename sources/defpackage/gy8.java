package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class gy8 extends View {
    public final hy8 a;

    public gy8(hy8 hy8Var, Context context) {
        super(context);
        this.a = hy8Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hy8 hy8Var = this.a;
        RectF rectF = hy8Var.E;
        Bitmap bitmap = hy8Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(hy8Var.H, (Rect) null, rectF, hy8Var.y);
        }
    }
}
