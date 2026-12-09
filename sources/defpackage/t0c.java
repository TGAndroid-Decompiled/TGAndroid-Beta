package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class t0c {
    public int a;
    public boolean b;
    public w0c c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final gn k;
    public final y0c l;

    public t0c(y0c y0cVar) {
        this.l = y0cVar;
        this.k = new gn(360L, y0cVar, t63.h);
    }

    public final void a(boolean z) {
        y0c y0cVar = this.l;
        if (y0cVar.getMeasuredWidth() > 0) {
            w0c w0cVar = this.c;
            if (w0cVar != null) {
                if (z) {
                    w0cVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = y0cVar.w1;
            int i2 = y0cVar.z1;
            int i3 = (i - i2) - i2;
            int M = bm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new w0c(y0cVar, z2, str, i3, M, l, y0cVar.getMaxScrollDuration(), y0cVar.a1, y0cVar.b1, new psb(this, (byte) 11));
        }
    }

    public final void b() {
        y0c y0cVar = this.l;
        ArrayList arrayList = y0cVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            r0c r0cVar = (r0c) arrayList.get(this.a);
            if (y0cVar.getMeasuredWidth() <= 0 || r0cVar != null) {
                return;
            }
            arrayList.set(this.a, new r0c(y0cVar, this.d, (y0cVar.getMeasuredWidth() - y0cVar.getPaddingLeft()) - y0cVar.getPaddingRight()));
        }
    }
}
