package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class sua {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final tua g;

    public sua(tua tuaVar) {
        this.g = tuaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        tua tuaVar = this.g;
        RectF rectF2 = tuaVar.a;
        had hadVar = Utilities.c;
        this.e = j + 2000 + hadVar.nextInt(1000);
        if (z) {
            rectF = tuaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) hadVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) hadVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        hadVar.nextInt(50);
        this.f = 0.0f;
    }
}
