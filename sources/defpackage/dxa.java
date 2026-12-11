package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class dxa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final exa g;

    public dxa(exa exaVar) {
        this.g = exaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        exa exaVar = this.g;
        RectF rectF2 = exaVar.a;
        mcd mcdVar = Utilities.c;
        this.e = j + 2000 + mcdVar.nextInt(1000);
        if (z) {
            rectF = exaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) mcdVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) mcdVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        mcdVar.nextInt(50);
        this.f = 0.0f;
    }
}
