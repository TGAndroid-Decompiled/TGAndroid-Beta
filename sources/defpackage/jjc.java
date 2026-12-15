package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class jjc extends ColorDrawable {
    public final int a;
    public final rxb b;

    public jjc(int i, rxb rxbVar) {
        super(vxb.u0(i, rxbVar));
        this.a = i;
        this.b = rxbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = vxb.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
