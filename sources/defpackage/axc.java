package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class axc extends View {
    public jxa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        jxa jxaVar;
        if (!this.b && (jxaVar = this.a) != null) {
            jxaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
