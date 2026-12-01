package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class bsc extends View {
    public ssa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        ssa ssaVar;
        if (!this.b && (ssaVar = this.a) != null) {
            ssaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
