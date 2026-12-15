package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class nxc extends View {
    public pxa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        pxa pxaVar;
        if (!this.b && (pxaVar = this.a) != null) {
            pxaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
