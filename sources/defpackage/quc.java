package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class quc extends View {
    public cva a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        cva cvaVar;
        if (!this.b && (cvaVar = this.a) != null) {
            cvaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
