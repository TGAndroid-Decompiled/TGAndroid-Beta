package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class szb {
    public int a;
    public boolean b;
    public vzb c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final um k;
    public final xzb l;

    public szb(xzb xzbVar) {
        this.l = xzbVar;
        this.k = new um(360L, xzbVar, j63.h);
    }

    public final void a(boolean z) {
        xzb xzbVar = this.l;
        if (xzbVar.getMeasuredWidth() > 0) {
            vzb vzbVar = this.c;
            if (vzbVar != null) {
                if (z) {
                    vzbVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = xzbVar.w1;
            int i2 = xzbVar.z1;
            int i3 = (i - i2) - i2;
            int M = pl.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new vzb(xzbVar, z2, str, i3, M, l, xzbVar.getMaxScrollDuration(), xzbVar.a1, xzbVar.b1, new pub(this, (byte) 5));
        }
    }

    public final void b() {
        xzb xzbVar = this.l;
        ArrayList arrayList = xzbVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            qzb qzbVar = (qzb) arrayList.get(this.a);
            if (xzbVar.getMeasuredWidth() <= 0 || qzbVar != null) {
                return;
            }
            arrayList.set(this.a, new qzb(xzbVar, this.d, (xzbVar.getMeasuredWidth() - xzbVar.getPaddingLeft()) - xzbVar.getPaddingRight()));
        }
    }
}
