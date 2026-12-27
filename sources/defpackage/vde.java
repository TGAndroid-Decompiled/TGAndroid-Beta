package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class vde extends ColorDrawable {
    public final int a;
    public final krd b;

    public vde(int i, krd krdVar) {
        super(ord.u0(i, krdVar));
        this.a = i;
        this.b = krdVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = ord.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
