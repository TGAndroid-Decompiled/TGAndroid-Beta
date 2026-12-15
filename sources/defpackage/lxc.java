package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class lxc extends View {
    public nxa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        nxa nxaVar;
        if (!this.b && (nxaVar = this.a) != null) {
            nxaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
