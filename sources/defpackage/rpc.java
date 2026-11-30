package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class rpc extends View {
    public jqa a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        jqa jqaVar;
        if (!this.b && (jqaVar = this.a) != null) {
            jqaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
