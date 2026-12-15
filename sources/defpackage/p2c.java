package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class p2c {
    public int a;
    public boolean b;
    public s2c c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final gn k;
    public final u2c l;

    public p2c(u2c u2cVar) {
        this.l = u2cVar;
        this.k = new gn(360L, u2cVar, f73.h);
    }

    public final void a(boolean z) {
        u2c u2cVar = this.l;
        if (u2cVar.getMeasuredWidth() > 0) {
            s2c s2cVar = this.c;
            if (s2cVar != null) {
                if (z) {
                    s2cVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = u2cVar.w1;
            int i2 = u2cVar.z1;
            int i3 = (i - i2) - i2;
            int M = bm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new s2c(u2cVar, z2, str, i3, M, l, u2cVar.getMaxScrollDuration(), u2cVar.a1, u2cVar.b1, new fub(this, (byte) 12));
        }
    }

    public final void b() {
        u2c u2cVar = this.l;
        ArrayList arrayList = u2cVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            n2c n2cVar = (n2c) arrayList.get(this.a);
            if (u2cVar.getMeasuredWidth() <= 0 || n2cVar != null) {
                return;
            }
            arrayList.set(this.a, new n2c(u2cVar, this.d, (u2cVar.getMeasuredWidth() - u2cVar.getPaddingLeft()) - u2cVar.getPaddingRight()));
        }
    }
}
