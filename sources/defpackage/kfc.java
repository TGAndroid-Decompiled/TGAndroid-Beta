package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class kfc extends ColorDrawable {
    public final int a;
    public final stb b;

    public kfc(int i, stb stbVar) {
        super(xtb.v0(i, stbVar));
        this.a = i;
        this.b = stbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int v0 = xtb.v0(this.a, this.b);
        if (getColor() != v0) {
            setColor(v0);
        }
        super.draw(canvas);
    }
}
