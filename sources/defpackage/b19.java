package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class b19 extends View {
    public final c19 a;

    public b19(c19 c19Var, Context context) {
        super(context);
        this.a = c19Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        c19 c19Var = this.a;
        RectF rectF = c19Var.E;
        Bitmap bitmap = c19Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(c19Var.H, (Rect) null, rectF, c19Var.y);
        }
    }
}
