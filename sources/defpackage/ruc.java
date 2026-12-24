package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class ruc extends ColorDrawable {
    public final int a;
    public final h8c b;

    public ruc(int i, h8c h8cVar) {
        super(l8c.u0(i, h8cVar));
        this.a = i;
        this.b = h8cVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = l8c.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
