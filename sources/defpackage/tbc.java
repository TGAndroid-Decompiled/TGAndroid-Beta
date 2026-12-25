package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class tbc {
    public int a;
    public boolean b;
    public ybc c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final io k;
    public final acc l;

    public tbc(acc accVar) {
        this.l = accVar;
        this.k = new io(360L, accVar, k93.h);
    }

    public final void a(boolean z) {
        acc accVar = this.l;
        if (accVar.getMeasuredWidth() > 0) {
            ybc ybcVar = this.c;
            if (ybcVar != null) {
                if (z) {
                    ybcVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = accVar.H1;
            int i2 = accVar.K1;
            int i3 = (i - i2) - i2;
            int M = cn.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new ybc(accVar, z2, str, i3, M, l, accVar.getMaxScrollDuration(), accVar.d1, accVar.e1, new tsb(this, (byte) 24));
        }
    }

    public final void b() {
        acc accVar = this.l;
        ArrayList arrayList = accVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            rbc rbcVar = (rbc) arrayList.get(this.a);
            if (accVar.getMeasuredWidth() <= 0 || rbcVar != null) {
                return;
            }
            arrayList.set(this.a, new rbc(accVar, this.d, (accVar.getMeasuredWidth() - accVar.getPaddingLeft()) - accVar.getPaddingRight()));
        }
    }
}
