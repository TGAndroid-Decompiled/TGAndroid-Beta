package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class gsc extends View {
    public wsa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        wsa wsaVar;
        if (!this.b && (wsaVar = this.a) != null) {
            wsaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
