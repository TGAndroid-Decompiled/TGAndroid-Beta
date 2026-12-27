package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class ote extends View {
    public a7b a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        a7b a7bVar;
        if (!this.b && (a7bVar = this.a) != null) {
            a7bVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
