package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class ujc extends ColorDrawable {
    public final int a;
    public final cyb b;

    public ujc(int i, cyb cybVar) {
        super(gyb.u0(i, cybVar));
        this.a = i;
        this.b = cybVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = gyb.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
