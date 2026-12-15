package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class r2c {
    public int a;
    public boolean b;
    public u2c c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final gn k;
    public final w2c l;

    public r2c(w2c w2cVar) {
        this.l = w2cVar;
        this.k = new gn(360L, w2cVar, f73.h);
    }

    public final void a(boolean z) {
        w2c w2cVar = this.l;
        if (w2cVar.getMeasuredWidth() > 0) {
            u2c u2cVar = this.c;
            if (u2cVar != null) {
                if (z) {
                    u2cVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = w2cVar.w1;
            int i2 = w2cVar.z1;
            int i3 = (i - i2) - i2;
            int M = bm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new u2c(w2cVar, z2, str, i3, M, l, w2cVar.getMaxScrollDuration(), w2cVar.a1, w2cVar.b1, new wrb(this, (byte) 13));
        }
    }

    public final void b() {
        w2c w2cVar = this.l;
        ArrayList arrayList = w2cVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            p2c p2cVar = (p2c) arrayList.get(this.a);
            if (w2cVar.getMeasuredWidth() <= 0 || p2cVar != null) {
                return;
            }
            arrayList.set(this.a, new p2c(w2cVar, this.d, (w2cVar.getMeasuredWidth() - w2cVar.getPaddingLeft()) - w2cVar.getPaddingRight()));
        }
    }
}
