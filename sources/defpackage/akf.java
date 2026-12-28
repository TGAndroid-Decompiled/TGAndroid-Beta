package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class akf extends View {
    public yva a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        yva yvaVar;
        if (!this.b && (yvaVar = this.a) != null) {
            yvaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
