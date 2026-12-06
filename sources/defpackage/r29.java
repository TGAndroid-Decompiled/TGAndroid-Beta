package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class r29 extends View {
    public final s29 a;

    public r29(s29 s29Var, Context context) {
        super(context);
        this.a = s29Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        s29 s29Var = this.a;
        RectF rectF = s29Var.E;
        Bitmap bitmap = s29Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(s29Var.H, (Rect) null, rectF, s29Var.y);
        }
    }
}
