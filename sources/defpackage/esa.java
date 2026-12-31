package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class esa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final fsa g;

    public esa(fsa fsaVar) {
        this.g = fsaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        fsa fsaVar = this.g;
        RectF rectF2 = fsaVar.a;
        rcg rcgVar = Utilities.c;
        this.e = j + 2000 + rcgVar.nextInt(1000);
        if (z) {
            rectF = fsaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) rcgVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) rcgVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        rcgVar.nextInt(50);
        this.f = 0.0f;
    }
}
