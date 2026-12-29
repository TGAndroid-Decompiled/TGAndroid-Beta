package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class e8f extends ColorDrawable {
    public final int a;
    public final ule b;

    public e8f(int i, ule uleVar) {
        super(yle.u0(i, uleVar));
        this.a = i;
        this.b = uleVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = yle.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
