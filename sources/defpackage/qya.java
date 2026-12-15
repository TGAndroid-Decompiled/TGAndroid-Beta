package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class qya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final rya g;

    public qya(rya ryaVar) {
        this.g = ryaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        rya ryaVar = this.g;
        RectF rectF2 = ryaVar.a;
        qed qedVar = Utilities.c;
        this.e = j + 2000 + qedVar.nextInt(1000);
        if (z) {
            rectF = ryaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) qedVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) qedVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        qedVar.nextInt(50);
        this.f = 0.0f;
    }
}
