package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class btc extends View {
    public pta a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        pta ptaVar;
        if (!this.b && (ptaVar = this.a) != null) {
            ptaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
