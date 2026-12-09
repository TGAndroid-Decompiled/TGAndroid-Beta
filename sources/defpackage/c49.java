package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class c49 extends View {
    public final d49 a;

    public c49(d49 d49Var, Context context) {
        super(context);
        this.a = d49Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d49 d49Var = this.a;
        RectF rectF = d49Var.E;
        Bitmap bitmap = d49Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(d49Var.H, (Rect) null, rectF, d49Var.y);
        }
    }
}
