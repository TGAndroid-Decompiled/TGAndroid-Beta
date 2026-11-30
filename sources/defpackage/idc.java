package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class idc extends ColorDrawable {
    public final int a;
    public final trb b;

    public idc(int i, trb trbVar) {
        super(xrb.v0(i, trbVar));
        this.a = i;
        this.b = trbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int v0 = xrb.v0(this.a, this.b);
        if (getColor() != v0) {
            setColor(v0);
        }
        super.draw(canvas);
    }
}
