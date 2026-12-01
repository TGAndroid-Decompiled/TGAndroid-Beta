package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class kec extends ColorDrawable {
    public final int a;
    public final vsb b;

    public kec(int i, vsb vsbVar) {
        super(zsb.v0(i, vsbVar));
        this.a = i;
        this.b = vsbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int v0 = zsb.v0(this.a, this.b);
        if (getColor() != v0) {
            setColor(v0);
        }
        super.draw(canvas);
    }
}
