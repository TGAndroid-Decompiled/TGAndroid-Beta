package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class q0b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final r0b g;

    public q0b(r0b r0bVar) {
        this.g = r0bVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        r0b r0bVar = this.g;
        RectF rectF2 = r0bVar.a;
        cid cidVar = Utilities.c;
        this.e = j + 2000 + cidVar.nextInt(1000);
        if (z) {
            rectF = r0bVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) cidVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) cidVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        cidVar.nextInt(50);
        this.f = 0.0f;
    }
}
