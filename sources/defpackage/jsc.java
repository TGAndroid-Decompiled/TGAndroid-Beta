package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class jsc extends ColorDrawable {
    public final int a;
    public final f6c b;

    public jsc(int i, f6c f6cVar) {
        super(j6c.u0(i, f6cVar));
        this.a = i;
        this.b = f6cVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int u0 = j6c.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
