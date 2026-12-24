package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class iad extends View {
    public h7b a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        h7b h7bVar;
        if (!this.b && (h7bVar = this.a) != null) {
            h7bVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
