package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class o6b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final p6b g;

    public o6b(p6b p6bVar) {
        this.g = p6bVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        p6b p6bVar = this.g;
        RectF rectF2 = p6bVar.a;
        dpd dpdVar = Utilities.c;
        this.e = j + 2000 + dpdVar.nextInt(1000);
        if (z) {
            rectF = p6bVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) dpdVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) dpdVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        dpdVar.nextInt(50);
        this.f = 0.0f;
    }
}
