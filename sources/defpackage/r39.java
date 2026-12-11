package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class r39 extends View {
    public final s39 a;

    public r39(s39 s39Var, Context context) {
        super(context);
        this.a = s39Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        s39 s39Var = this.a;
        RectF rectF = s39Var.E;
        Bitmap bitmap = s39Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(s39Var.H, (Rect) null, rectF, s39Var.y);
        }
    }
}
