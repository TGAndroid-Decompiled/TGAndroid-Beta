package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class vra {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final wra g;

    public vra(wra wraVar) {
        this.g = wraVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        wra wraVar = this.g;
        RectF rectF2 = wraVar.a;
        y6d y6dVar = Utilities.c;
        this.e = j + 2000 + y6dVar.nextInt(1000);
        if (z) {
            rectF = wraVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) y6dVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) y6dVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        y6dVar.nextInt(50);
        this.f = 0.0f;
    }
}
