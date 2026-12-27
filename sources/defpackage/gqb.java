package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class gqb extends FrameLayout {
    public fn8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final uvb e;

    public gqb(uvb uvbVar, Context context) {
        super(context);
        this.e = uvbVar;
    }

    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            invalidate();
            this.a.setIsVisible(z);
            this.e.A();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d) {
            return;
        }
        super.dispatchDraw(canvas);
    }
}
