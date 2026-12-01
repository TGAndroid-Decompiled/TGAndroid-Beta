package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class j09 extends View {
    public final k09 a;

    public j09(k09 k09Var, Context context) {
        super(context);
        this.a = k09Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        k09 k09Var = this.a;
        RectF rectF = k09Var.E;
        Bitmap bitmap = k09Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(k09Var.H, (Rect) null, rectF, k09Var.y);
        }
    }
}
