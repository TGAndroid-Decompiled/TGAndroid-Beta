package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class rb9 extends View {
    public final sb9 a;

    public rb9(sb9 sb9Var, Context context) {
        super(context);
        this.a = sb9Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        sb9 sb9Var = this.a;
        RectF rectF = sb9Var.H;
        Bitmap bitmap = sb9Var.K;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(sb9Var.K, (Rect) null, rectF, sb9Var.y);
        }
    }
}
