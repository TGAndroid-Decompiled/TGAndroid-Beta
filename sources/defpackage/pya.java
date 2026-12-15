package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class pya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final qya g;

    public pya(qya qyaVar) {
        this.g = qyaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        qya qyaVar = this.g;
        RectF rectF2 = qyaVar.a;
        oed oedVar = Utilities.c;
        this.e = j + 2000 + oedVar.nextInt(1000);
        if (z) {
            rectF = qyaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) oedVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) oedVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        oedVar.nextInt(50);
        this.f = 0.0f;
    }
}
