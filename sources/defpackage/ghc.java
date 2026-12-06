package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class ghc extends ColorDrawable {
    public final int a;
    public final nvb b;

    public ghc(int i, nvb nvbVar) {
        super(svb.w0(i, nvbVar));
        this.a = i;
        this.b = nvbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int w0 = svb.w0(this.a, this.b);
        if (getColor() != w0) {
            setColor(w0);
        }
        super.draw(canvas);
    }
}
