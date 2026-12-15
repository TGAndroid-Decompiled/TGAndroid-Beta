package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class n2c {
    public int a;
    public boolean b;
    public q2c c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final gn k;
    public final s2c l;

    public n2c(s2c s2cVar) {
        this.l = s2cVar;
        this.k = new gn(360L, s2cVar, f73.h);
    }

    public final void a(boolean z) {
        s2c s2cVar = this.l;
        if (s2cVar.getMeasuredWidth() > 0) {
            q2c q2cVar = this.c;
            if (q2cVar != null) {
                if (z) {
                    q2cVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = s2cVar.w1;
            int i2 = s2cVar.z1;
            int i3 = (i - i2) - i2;
            int M = bm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new q2c(s2cVar, z2, str, i3, M, l, s2cVar.getMaxScrollDuration(), s2cVar.a1, s2cVar.b1, new cub(this, (byte) 12));
        }
    }

    public final void b() {
        s2c s2cVar = this.l;
        ArrayList arrayList = s2cVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            l2c l2cVar = (l2c) arrayList.get(this.a);
            if (s2cVar.getMeasuredWidth() <= 0 || l2cVar != null) {
                return;
            }
            arrayList.set(this.a, new l2c(s2cVar, this.d, (s2cVar.getMeasuredWidth() - s2cVar.getPaddingLeft()) - s2cVar.getPaddingRight()));
        }
    }
}
