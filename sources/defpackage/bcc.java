package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class bcc extends ColorDrawable {
    public final int a;
    public final kqb b;

    public bcc(int i, kqb kqbVar) {
        super(pqb.v0(i, kqbVar));
        this.a = i;
        this.b = kqbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int v0 = pqb.v0(this.a, this.b);
        if (getColor() != v0) {
            setColor(v0);
        }
        super.draw(canvas);
    }
}
