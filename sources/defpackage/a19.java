package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class a19 extends View {
    public final b19 a;

    public a19(b19 b19Var, Context context) {
        super(context);
        this.a = b19Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        b19 b19Var = this.a;
        RectF rectF = b19Var.E;
        Bitmap bitmap = b19Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(b19Var.H, (Rect) null, rectF, b19Var.y);
        }
    }
}
