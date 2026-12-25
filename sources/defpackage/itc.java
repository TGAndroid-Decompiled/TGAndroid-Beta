package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class itc extends ColorDrawable {
    public final int a;
    public final z6c b;

    public itc(int i, z6c z6cVar) {
        super(d7c.u0(i, z6cVar));
        this.a = i;
        this.b = z6cVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = d7c.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
