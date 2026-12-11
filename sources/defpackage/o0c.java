package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class o0c {
    public int a;
    public boolean b;
    public r0c c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final fn k;
    public final t0c l;

    public o0c(t0c t0cVar) {
        this.l = t0cVar;
        this.k = new fn(360L, t0cVar, r63.h);
    }

    public final void a(boolean z) {
        t0c t0cVar = this.l;
        if (t0cVar.getMeasuredWidth() > 0) {
            r0c r0cVar = this.c;
            if (r0cVar != null) {
                if (z) {
                    r0cVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = t0cVar.w1;
            int i2 = t0cVar.z1;
            int i3 = (i - i2) - i2;
            int M = am.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new r0c(t0cVar, z2, str, i3, M, l, t0cVar.getMaxScrollDuration(), t0cVar.a1, t0cVar.b1, new hub(this, (byte) 9));
        }
    }

    public final void b() {
        t0c t0cVar = this.l;
        ArrayList arrayList = t0cVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            m0c m0cVar = (m0c) arrayList.get(this.a);
            if (t0cVar.getMeasuredWidth() <= 0 || m0cVar != null) {
                return;
            }
            arrayList.set(this.a, new m0c(t0cVar, this.d, (t0cVar.getMeasuredWidth() - t0cVar.getPaddingLeft()) - t0cVar.getPaddingRight()));
        }
    }
}
