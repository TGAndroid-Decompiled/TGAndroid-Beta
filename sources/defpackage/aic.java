package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class aic extends ColorDrawable {
    public final int a;
    public final iwb b;

    public aic(int i, iwb iwbVar) {
        super(nwb.w0(i, iwbVar));
        this.a = i;
        this.b = iwbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int w0 = nwb.w0(this.a, this.b);
        if (getColor() != w0) {
            setColor(w0);
        }
        super.draw(canvas);
    }
}
