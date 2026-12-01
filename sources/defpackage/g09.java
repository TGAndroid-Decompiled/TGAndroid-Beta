package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class g09 extends View {
    public final h09 a;

    public g09(h09 h09Var, Context context) {
        super(context);
        this.a = h09Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        h09 h09Var = this.a;
        RectF rectF = h09Var.E;
        Bitmap bitmap = h09Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(h09Var.H, (Rect) null, rectF, h09Var.y);
        }
    }
}
