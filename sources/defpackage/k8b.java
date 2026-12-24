package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class k8b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final l8b g;

    public k8b(l8b l8bVar) {
        this.g = l8bVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        l8b l8bVar = this.g;
        RectF rectF2 = l8bVar.a;
        srd srdVar = Utilities.c;
        this.e = j + 2000 + srdVar.nextInt(1000);
        if (z) {
            rectF = l8bVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) srdVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) srdVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        srdVar.nextInt(50);
        this.f = 0.0f;
    }
}
