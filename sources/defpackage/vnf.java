package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class vnf extends View {
    public txa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        txa txaVar;
        if (!this.b && (txaVar = this.a) != null) {
            txaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
