package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class byb {
    public int a;
    public boolean b;
    public fyb c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final tm k;
    public final hyb l;

    public byb(hyb hybVar) {
        this.l = hybVar;
        this.k = new tm(360L, hybVar, j63.h);
    }

    public final void a(boolean z) {
        hyb hybVar = this.l;
        if (hybVar.getMeasuredWidth() > 0) {
            fyb fybVar = this.c;
            if (fybVar != null) {
                if (z) {
                    fybVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = hybVar.w1;
            int i2 = hybVar.z1;
            int i3 = (i - i2) - i2;
            int M = ol.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new fyb(hybVar, z2, str, i3, M, l, hybVar.getMaxScrollDuration(), hybVar.a1, hybVar.b1, new ncb(this, (byte) 29));
        }
    }

    public final void b() {
        hyb hybVar = this.l;
        ArrayList arrayList = hybVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            zxb zxbVar = (zxb) arrayList.get(this.a);
            if (hybVar.getMeasuredWidth() <= 0 || zxbVar != null) {
                return;
            }
            arrayList.set(this.a, new zxb(hybVar, this.d, (hybVar.getMeasuredWidth() - hybVar.getPaddingLeft()) - hybVar.getPaddingRight()));
        }
    }
}
