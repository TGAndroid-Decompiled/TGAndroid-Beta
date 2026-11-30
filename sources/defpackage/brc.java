package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class brc extends View {
    public rra a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        rra rraVar;
        if (!this.b && (rraVar = this.a) != null) {
            rraVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
