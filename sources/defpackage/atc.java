package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class atc extends View {
    public ota a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        ota otaVar;
        if (!this.b && (otaVar = this.a) != null) {
            otaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
