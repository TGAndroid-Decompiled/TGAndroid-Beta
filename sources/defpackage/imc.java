package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class imc extends ColorDrawable {
    public final int a;
    public final k0c b;

    public imc(int i, k0c k0cVar) {
        super(p0c.u0(i, k0cVar));
        this.a = i;
        this.b = k0cVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = p0c.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
