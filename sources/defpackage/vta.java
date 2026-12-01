package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class vta {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final wta g;

    public vta(wta wtaVar) {
        this.g = wtaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        wta wtaVar = this.g;
        RectF rectF2 = wtaVar.a;
        e9d e9dVar = Utilities.c;
        this.e = j + 2000 + e9dVar.nextInt(1000);
        if (z) {
            rectF = wtaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) e9dVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) e9dVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        e9dVar.nextInt(50);
        this.f = 0.0f;
    }
}
