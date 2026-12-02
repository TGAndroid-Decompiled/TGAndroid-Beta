package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class cyb {
    public int a;
    public boolean b;
    public gyb c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final tm k;
    public final iyb l;

    public cyb(iyb iybVar) {
        this.l = iybVar;
        this.k = new tm(360L, iybVar, j63.h);
    }

    public final void a(boolean z) {
        iyb iybVar = this.l;
        if (iybVar.getMeasuredWidth() > 0) {
            gyb gybVar = this.c;
            if (gybVar != null) {
                if (z) {
                    gybVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = iybVar.w1;
            int i2 = iybVar.z1;
            int i3 = (i - i2) - i2;
            int M = ol.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new gyb(iybVar, z2, str, i3, M, l, iybVar.getMaxScrollDuration(), iybVar.a1, iybVar.b1, new ocb(this, (byte) 29));
        }
    }

    public final void b() {
        iyb iybVar = this.l;
        ArrayList arrayList = iybVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            ayb aybVar = (ayb) arrayList.get(this.a);
            if (iybVar.getMeasuredWidth() <= 0 || aybVar != null) {
                return;
            }
            arrayList.set(this.a, new ayb(iybVar, this.d, (iybVar.getMeasuredWidth() - iybVar.getPaddingLeft()) - iybVar.getPaddingRight()));
        }
    }
}
