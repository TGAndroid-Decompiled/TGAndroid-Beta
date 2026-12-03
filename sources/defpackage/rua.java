package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class rua {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final sua g;

    public rua(sua suaVar) {
        this.g = suaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        sua suaVar = this.g;
        RectF rectF2 = suaVar.a;
        gad gadVar = Utilities.c;
        this.e = j + 2000 + gadVar.nextInt(1000);
        if (z) {
            rectF = suaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) gadVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) gadVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        gadVar.nextInt(50);
        this.f = 0.0f;
    }
}
