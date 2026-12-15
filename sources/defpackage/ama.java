package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class ama {
    public final gd a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public ama(View view) {
        gd gdVar = new gd(view, (byte) 5);
        this.b = System.currentTimeMillis();
        this.a = gdVar;
        oed oedVar = Utilities.c;
        this.c = bm.U1(5.0f, 9.0f, Utilities.l(oedVar.nextFloat()));
        this.d = bm.U1(2.5f, 5.0f, Utilities.l(oedVar.nextFloat()));
        this.e = bm.U1(2.5f, 5.2f, Utilities.l(oedVar.nextFloat()));
    }

    public final void a(Canvas canvas, float f) {
        float currentTimeMillis = ((float) (System.currentTimeMillis() - this.b)) / 1000.0f;
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(((float) Math.sin(this.c * currentTimeMillis * 3.141592653589793d)) * 1.0f * f);
        canvas.translate(((float) Math.cos(this.d * currentTimeMillis * 3.141592653589793d)) * bm.M(0.5f) * f, ((float) Math.sin(currentTimeMillis * this.e * 3.141592653589793d)) * bm.M(0.5f) * f);
        canvas.translate(-0.0f, -0.0f);
        if (f > 0.0f) {
            this.a.run();
        }
    }
}
