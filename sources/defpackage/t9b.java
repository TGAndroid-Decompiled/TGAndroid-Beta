package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class t9b extends FrameLayout {
    public x88 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final bfb e;

    public t9b(bfb bfbVar, Context context) {
        super(context);
        this.e = bfbVar;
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
