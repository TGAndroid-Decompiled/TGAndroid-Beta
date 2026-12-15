package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class t49 extends View {
    public final u49 a;

    public t49(u49 u49Var, Context context) {
        super(context);
        this.a = u49Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        u49 u49Var = this.a;
        RectF rectF = u49Var.E;
        Bitmap bitmap = u49Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(u49Var.H, (Rect) null, rectF, u49Var.y);
        }
    }
}
