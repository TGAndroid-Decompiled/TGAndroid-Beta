package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class qjc extends ColorDrawable {
    public final int a;
    public final yxb b;

    public qjc(int i, yxb yxbVar) {
        super(cyb.u0(i, yxbVar));
        this.a = i;
        this.b = yxbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = cyb.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
