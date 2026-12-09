package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class jxa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final kxa g;

    public jxa(kxa kxaVar) {
        this.g = kxaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        kxa kxaVar = this.g;
        RectF rectF2 = kxaVar.a;
        ucd ucdVar = Utilities.c;
        this.e = j + 2000 + ucdVar.nextInt(1000);
        if (z) {
            rectF = kxaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) ucdVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) ucdVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        ucdVar.nextInt(50);
        this.f = 0.0f;
    }
}
