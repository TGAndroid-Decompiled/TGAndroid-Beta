package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class mcc extends ColorDrawable {
    public final int a;
    public final wqb b;

    public mcc(int i, wqb wqbVar) {
        super(brb.v0(i, wqbVar));
        this.a = i;
        this.b = wqbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int v0 = brb.v0(this.a, this.b);
        if (getColor() != v0) {
            setColor(v0);
        }
        super.draw(canvas);
    }
}
