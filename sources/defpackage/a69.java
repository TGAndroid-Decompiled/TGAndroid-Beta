package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class a69 extends View {
    public final b69 a;

    public a69(b69 b69Var, Context context) {
        super(context);
        this.a = b69Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        b69 b69Var = this.a;
        RectF rectF = b69Var.H;
        Bitmap bitmap = b69Var.K;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(b69Var.K, (Rect) null, rectF, b69Var.y);
        }
    }
}
