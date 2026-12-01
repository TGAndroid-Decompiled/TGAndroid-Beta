package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class esc extends View {
    public vsa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        vsa vsaVar;
        if (!this.b && (vsaVar = this.a) != null) {
            vsaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
