package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class bqc extends View {
    public sqa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        sqa sqaVar;
        if (!this.b && (sqaVar = this.a) != null) {
            sqaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
