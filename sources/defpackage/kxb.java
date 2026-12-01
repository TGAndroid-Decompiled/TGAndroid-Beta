package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class kxb {
    public int a;
    public boolean b;
    public nxb c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final lm k;
    public final pxb l;

    public kxb(pxb pxbVar) {
        this.l = pxbVar;
        this.k = new lm(360L, pxbVar, q53.h);
    }

    public final void a(boolean z) {
        pxb pxbVar = this.l;
        if (pxbVar.getMeasuredWidth() > 0) {
            nxb nxbVar = this.c;
            if (nxbVar != null) {
                if (z) {
                    nxbVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = pxbVar.w1;
            int i2 = pxbVar.z1;
            int i3 = (i - i2) - i2;
            int M = gl.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new nxb(pxbVar, z2, str, i3, M, l, pxbVar.getMaxScrollDuration(), pxbVar.a1, pxbVar.b1, new hxb(this, (byte) 1));
        }
    }

    public final void b() {
        pxb pxbVar = this.l;
        ArrayList arrayList = pxbVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            ixb ixbVar = (ixb) arrayList.get(this.a);
            if (pxbVar.getMeasuredWidth() <= 0 || ixbVar != null) {
                return;
            }
            arrayList.set(this.a, new ixb(pxbVar, this.d, (pxbVar.getMeasuredWidth() - pxbVar.getPaddingLeft()) - pxbVar.getPaddingRight()));
        }
    }
}
