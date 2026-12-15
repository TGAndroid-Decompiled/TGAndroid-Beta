package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class sya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final tya g;

    public sya(tya tyaVar) {
        this.g = tyaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        tya tyaVar = this.g;
        RectF rectF2 = tyaVar.a;
        sed sedVar = Utilities.c;
        this.e = j + 2000 + sedVar.nextInt(1000);
        if (z) {
            rectF = tyaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) sedVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) sedVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        sedVar.nextInt(50);
        this.f = 0.0f;
    }
}
