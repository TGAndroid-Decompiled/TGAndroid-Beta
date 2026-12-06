package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class nwa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final owa g;

    public nwa(owa owaVar) {
        this.g = owaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        owa owaVar = this.g;
        RectF rectF2 = owaVar.a;
        bcd bcdVar = Utilities.c;
        this.e = j + 2000 + bcdVar.nextInt(1000);
        if (z) {
            rectF = owaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) bcdVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) bcdVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        bcdVar.nextInt(50);
        this.f = 0.0f;
    }
}
