package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class jfc extends ColorDrawable {
    public final int a;
    public final rtb b;

    public jfc(int i, rtb rtbVar) {
        super(wtb.v0(i, rtbVar));
        this.a = i;
        this.b = rtbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int v0 = wtb.v0(this.a, this.b);
        if (getColor() != v0) {
            setColor(v0);
        }
        super.draw(canvas);
    }
}
