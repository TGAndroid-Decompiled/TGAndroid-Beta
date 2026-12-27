package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class d8b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final e8b g;

    public d8b(e8b e8bVar) {
        this.g = e8bVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        e8b e8bVar = this.g;
        RectF rectF2 = e8bVar.a;
        xaf xafVar = Utilities.c;
        this.e = j + 2000 + xafVar.nextInt(1000);
        if (z) {
            rectF = e8bVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) xafVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) xafVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        xafVar.nextInt(50);
        this.f = 0.0f;
    }
}
