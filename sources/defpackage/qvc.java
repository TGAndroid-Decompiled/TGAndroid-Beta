package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class qvc extends View {
    public gwa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        gwa gwaVar;
        if (!this.b && (gwaVar = this.a) != null) {
            gwaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
