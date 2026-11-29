package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class hvb {
    public int a;
    public boolean b;
    public kvb c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final mn k;
    public final mvb l;

    public hvb(mvb mvbVar) {
        this.l = mvbVar;
        this.k = new mn(360L, mvbVar, r53.h);
    }

    public final void a(boolean z) {
        mvb mvbVar = this.l;
        if (mvbVar.getMeasuredWidth() > 0) {
            kvb kvbVar = this.c;
            if (kvbVar != null) {
                if (z) {
                    kvbVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = mvbVar.w1;
            int i2 = mvbVar.z1;
            int i3 = (i - i2) - i2;
            int L = hm.L(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new kvb(mvbVar, z2, str, i3, L, l, mvbVar.getMaxScrollDuration(), mvbVar.a1, mvbVar.b1, new bab(this, (byte) 28));
        }
    }

    public final void b() {
        mvb mvbVar = this.l;
        ArrayList arrayList = mvbVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            fvb fvbVar = (fvb) arrayList.get(this.a);
            if (mvbVar.getMeasuredWidth() <= 0 || fvbVar != null) {
                return;
            }
            arrayList.set(this.a, new fvb(mvbVar, this.d, (mvbVar.getMeasuredWidth() - mvbVar.getPaddingLeft()) - mvbVar.getPaddingRight()));
        }
    }
}
