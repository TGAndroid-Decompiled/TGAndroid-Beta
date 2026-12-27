package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class fd9 extends View {
    public final gd9 a;

    public fd9(gd9 gd9Var, Context context) {
        super(context);
        this.a = gd9Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        gd9 gd9Var = this.a;
        RectF rectF = gd9Var.H;
        Bitmap bitmap = gd9Var.K;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(gd9Var.K, (Rect) null, rectF, gd9Var.y);
        }
    }
}
