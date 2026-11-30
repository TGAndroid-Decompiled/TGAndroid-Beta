package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class gz8 extends View {
    public final hz8 a;

    public gz8(hz8 hz8Var, Context context) {
        super(context);
        this.a = hz8Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hz8 hz8Var = this.a;
        RectF rectF = hz8Var.E;
        Bitmap bitmap = hz8Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(hz8Var.H, (Rect) null, rectF, hz8Var.y);
        }
    }
}
