package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class jga {
    public final fe a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public jga(View view) {
        fe feVar = new fe(view, (byte) 5);
        this.b = System.currentTimeMillis();
        this.a = feVar;
        rcg rcgVar = Utilities.c;
        this.c = pm.V1(5.0f, 9.0f, Utilities.l(rcgVar.nextFloat()));
        this.d = pm.V1(2.5f, 5.0f, Utilities.l(rcgVar.nextFloat()));
        this.e = pm.V1(2.5f, 5.2f, Utilities.l(rcgVar.nextFloat()));
    }

    public final void a(Canvas canvas, float f) {
        float currentTimeMillis = ((float) (System.currentTimeMillis() - this.b)) / 1000.0f;
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(((float) Math.sin(this.c * currentTimeMillis * 3.141592653589793d)) * 1.0f * f);
        canvas.translate(((float) Math.cos(this.d * currentTimeMillis * 3.141592653589793d)) * pm.M(0.5f) * f, ((float) Math.sin(currentTimeMillis * this.e * 3.141592653589793d)) * pm.M(0.5f) * f);
        canvas.translate(-0.0f, -0.0f);
        if (f > 0.0f) {
            this.a.run();
        }
    }
}
