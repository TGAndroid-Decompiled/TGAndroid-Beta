package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class k09 extends View {
    public final l09 a;

    public k09(l09 l09Var, Context context) {
        super(context);
        this.a = l09Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        l09 l09Var = this.a;
        RectF rectF = l09Var.E;
        Bitmap bitmap = l09Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(l09Var.H, (Rect) null, rectF, l09Var.y);
        }
    }
}
