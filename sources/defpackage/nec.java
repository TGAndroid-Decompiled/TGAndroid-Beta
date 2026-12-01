package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class nec extends ColorDrawable {
    public final int a;
    public final ysb b;

    public nec(int i, ysb ysbVar) {
        super(ctb.v0(i, ysbVar));
        this.a = i;
        this.b = ysbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int v0 = ctb.v0(this.a, this.b);
        if (getColor() != v0) {
            setColor(v0);
        }
        super.draw(canvas);
    }
}
