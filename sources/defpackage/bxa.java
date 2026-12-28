package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class bxa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final cxa g;

    public bxa(cxa cxaVar) {
        this.g = cxaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        cxa cxaVar = this.g;
        RectF rectF2 = cxaVar.a;
        h1g h1gVar = Utilities.c;
        this.e = j + 2000 + h1gVar.nextInt(1000);
        if (z) {
            rectF = cxaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) h1gVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) h1gVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        h1gVar.nextInt(50);
        this.f = 0.0f;
    }
}
