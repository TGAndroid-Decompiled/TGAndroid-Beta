package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class n4f extends ColorDrawable {
    public final int a;
    public final wie b;

    public n4f(int i, wie wieVar) {
        super(aje.u0(i, wieVar));
        this.a = i;
        this.b = wieVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = aje.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
