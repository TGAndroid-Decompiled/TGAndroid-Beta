package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class lqe {
    public int a;
    public boolean b;
    public pqe c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final sn k;
    public final rqe l;

    public lqe(rqe rqeVar) {
        this.l = rqeVar;
        this.k = new sn(360L, rqeVar, i63.h);
    }

    public final void a(boolean z) {
        rqe rqeVar = this.l;
        if (rqeVar.getMeasuredWidth() > 0) {
            pqe pqeVar = this.c;
            if (pqeVar != null) {
                if (z) {
                    pqeVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = rqeVar.H1;
            int i2 = rqeVar.K1;
            int i3 = (i - i2) - i2;
            int M = nm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new pqe(rqeVar, z2, str, i3, M, l, rqeVar.getMaxScrollDuration(), rqeVar.d1, rqeVar.e1, new vib(this, (byte) 27));
        }
    }

    public final void b() {
        rqe rqeVar = this.l;
        ArrayList arrayList = rqeVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            jqe jqeVar = (jqe) arrayList.get(this.a);
            if (rqeVar.getMeasuredWidth() <= 0 || jqeVar != null) {
                return;
            }
            arrayList.set(this.a, new jqe(rqeVar, this.d, (rqeVar.getMeasuredWidth() - rqeVar.getPaddingLeft()) - rqeVar.getPaddingRight()));
        }
    }
}
