package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class g5c {
    public int a;
    public boolean b;
    public k5c c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final gn k;
    public final m5c l;

    public g5c(m5c m5cVar) {
        this.l = m5cVar;
        this.k = new gn(360L, m5cVar, a73.h);
    }

    public final void a(boolean z) {
        m5c m5cVar = this.l;
        if (m5cVar.getMeasuredWidth() > 0) {
            k5c k5cVar = this.c;
            if (k5cVar != null) {
                if (z) {
                    k5cVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = m5cVar.E1;
            int i2 = m5cVar.H1;
            int i3 = (i - i2) - i2;
            int M = bm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new k5c(m5cVar, z2, str, i3, M, l, m5cVar.getMaxScrollDuration(), m5cVar.a1, m5cVar.b1, new eyb(this, (byte) 11));
        }
    }

    public final void b() {
        m5c m5cVar = this.l;
        ArrayList arrayList = m5cVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            e5c e5cVar = (e5c) arrayList.get(this.a);
            if (m5cVar.getMeasuredWidth() <= 0 || e5cVar != null) {
                return;
            }
            arrayList.set(this.a, new e5c(m5cVar, this.d, (m5cVar.getMeasuredWidth() - m5cVar.getPaddingLeft()) - m5cVar.getPaddingRight()));
        }
    }
}
