package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class i29 extends View {
    public final j29 a;

    public i29(j29 j29Var, Context context) {
        super(context);
        this.a = j29Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        j29 j29Var = this.a;
        RectF rectF = j29Var.E;
        Bitmap bitmap = j29Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(j29Var.H, (Rect) null, rectF, j29Var.y);
        }
    }
}
