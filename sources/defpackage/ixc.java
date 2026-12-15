package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class ixc extends View {
    public mxa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        mxa mxaVar;
        if (!this.b && (mxaVar = this.a) != null) {
            mxaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
