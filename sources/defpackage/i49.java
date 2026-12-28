package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class i49 extends View {
    public final j49 a;

    public i49(j49 j49Var, Context context) {
        super(context);
        this.a = j49Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        j49 j49Var = this.a;
        RectF rectF = j49Var.H;
        Bitmap bitmap = j49Var.K;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(j49Var.K, (Rect) null, rectF, j49Var.y);
        }
    }
}
