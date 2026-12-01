package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class pec extends ColorDrawable {
    public final int a;
    public final atb b;

    public pec(int i, atb atbVar) {
        super(etb.v0(i, atbVar));
        this.a = i;
        this.b = atbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int v0 = etb.v0(this.a, this.b);
        if (getColor() != v0) {
            setColor(v0);
        }
        super.draw(canvas);
    }
}
