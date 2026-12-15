package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class mya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final nya g;

    public mya(nya nyaVar) {
        this.g = nyaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        nya nyaVar = this.g;
        RectF rectF2 = nyaVar.a;
        fed fedVar = Utilities.c;
        this.e = j + 2000 + fedVar.nextInt(1000);
        if (z) {
            rectF = nyaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) fedVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) fedVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        fedVar.nextInt(50);
        this.f = 0.0f;
    }
}
