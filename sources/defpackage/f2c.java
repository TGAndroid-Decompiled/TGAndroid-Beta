package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class f2c {
    public int a;
    public boolean b;
    public i2c c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final gn k;
    public final k2c l;

    public f2c(k2c k2cVar) {
        this.l = k2cVar;
        this.k = new gn(360L, k2cVar, f73.h);
    }

    public final void a(boolean z) {
        k2c k2cVar = this.l;
        if (k2cVar.getMeasuredWidth() > 0) {
            i2c i2cVar = this.c;
            if (i2cVar != null) {
                if (z) {
                    i2cVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = k2cVar.w1;
            int i2 = k2cVar.z1;
            int i3 = (i - i2) - i2;
            int M = bm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new i2c(k2cVar, z2, str, i3, M, l, k2cVar.getMaxScrollDuration(), k2cVar.a1, k2cVar.b1, new vtb(this, (byte) 12));
        }
    }

    public final void b() {
        k2c k2cVar = this.l;
        ArrayList arrayList = k2cVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            d2c d2cVar = (d2c) arrayList.get(this.a);
            if (k2cVar.getMeasuredWidth() <= 0 || d2cVar != null) {
                return;
            }
            arrayList.set(this.a, new d2c(k2cVar, this.d, (k2cVar.getMeasuredWidth() - k2cVar.getPaddingLeft()) - k2cVar.getPaddingRight()));
        }
    }
}
