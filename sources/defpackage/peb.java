package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class peb extends FrameLayout {
    public dd8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final tjb e;

    public peb(tjb tjbVar, Context context) {
        super(context);
        this.e = tjbVar;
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
