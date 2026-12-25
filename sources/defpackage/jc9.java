package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class jc9 extends View {
    public final kc9 a;

    public jc9(kc9 kc9Var, Context context) {
        super(context);
        this.a = kc9Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kc9 kc9Var = this.a;
        RectF rectF = kc9Var.H;
        Bitmap bitmap = kc9Var.K;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(kc9Var.K, (Rect) null, rectF, kc9Var.y);
        }
    }
}
