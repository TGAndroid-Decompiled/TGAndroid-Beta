package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class fwa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final gwa g;

    public fwa(gwa gwaVar) {
        this.g = gwaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        gwa gwaVar = this.g;
        RectF rectF2 = gwaVar.a;
        vbd vbdVar = Utilities.c;
        this.e = j + 2000 + vbdVar.nextInt(1000);
        if (z) {
            rectF = gwaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) vbdVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) vbdVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        vbdVar.nextInt(50);
        this.f = 0.0f;
    }
}
