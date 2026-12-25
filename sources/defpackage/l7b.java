package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class l7b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final m7b g;

    public l7b(m7b m7bVar) {
        this.g = m7bVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        m7b m7bVar = this.g;
        RectF rectF2 = m7bVar.a;
        jqd jqdVar = Utilities.c;
        this.e = j + 2000 + jqdVar.nextInt(1000);
        if (z) {
            rectF = m7bVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) jqdVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) jqdVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        jqdVar.nextInt(50);
        this.f = 0.0f;
    }
}
