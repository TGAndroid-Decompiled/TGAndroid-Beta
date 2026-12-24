package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class t69 extends View {
    public final u69 a;

    public t69(u69 u69Var, Context context) {
        super(context);
        this.a = u69Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        u69 u69Var = this.a;
        RectF rectF = u69Var.E;
        Bitmap bitmap = u69Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(u69Var.H, (Rect) null, rectF, u69Var.y);
        }
    }
}
