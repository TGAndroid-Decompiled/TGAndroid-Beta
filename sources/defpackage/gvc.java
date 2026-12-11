package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class gvc extends View {
    public awa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        awa awaVar;
        if (!this.b && (awaVar = this.a) != null) {
            awaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
