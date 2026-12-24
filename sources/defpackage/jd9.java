package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class jd9 extends View {
    public final kd9 a;

    public jd9(kd9 kd9Var, Context context) {
        super(context);
        this.a = kd9Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kd9 kd9Var = this.a;
        RectF rectF = kd9Var.H;
        Bitmap bitmap = kd9Var.K;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(kd9Var.K, (Rect) null, rectF, kd9Var.y);
        }
    }
}
