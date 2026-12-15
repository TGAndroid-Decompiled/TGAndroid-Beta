package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class sjc extends ColorDrawable {
    public final int a;
    public final ayb b;

    public sjc(int i, ayb aybVar) {
        super(eyb.u0(i, aybVar));
        this.a = i;
        this.b = aybVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = eyb.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
