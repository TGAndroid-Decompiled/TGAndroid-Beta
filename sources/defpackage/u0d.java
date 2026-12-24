package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class u0d extends View {
    public nza a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        nza nzaVar;
        if (!this.b && (nzaVar = this.a) != null) {
            nzaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
