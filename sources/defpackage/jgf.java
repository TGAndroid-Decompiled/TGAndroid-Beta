package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class jgf extends ColorDrawable {
    public final int a;
    public final wue b;

    public jgf(int i, wue wueVar) {
        super(ave.u0(i, wueVar));
        this.a = i;
        this.b = wueVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = ave.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
