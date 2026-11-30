package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class usa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final vsa g;

    public usa(vsa vsaVar) {
        this.g = vsaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        vsa vsaVar = this.g;
        RectF rectF2 = vsaVar.a;
        e8d e8dVar = Utilities.c;
        this.e = j + 2000 + e8dVar.nextInt(1000);
        if (z) {
            rectF = vsaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) e8dVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) e8dVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        e8dVar.nextInt(50);
        this.f = 0.0f;
    }
}
