package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class qhc extends ColorDrawable {
    public final int a;
    public final ewb b;

    public qhc(int i, ewb ewbVar) {
        super(jwb.w0(i, ewbVar));
        this.a = i;
        this.b = ewbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int w0 = jwb.w0(this.a, this.b);
        if (getColor() != w0) {
            setColor(w0);
        }
        super.draw(canvas);
    }
}
