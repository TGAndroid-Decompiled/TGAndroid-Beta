package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class hxb {
    public int a;
    public boolean b;
    public lxb c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final lm k;
    public final nxb l;

    public hxb(nxb nxbVar) {
        this.l = nxbVar;
        this.k = new lm(360L, nxbVar, q53.h);
    }

    public final void a(boolean z) {
        nxb nxbVar = this.l;
        if (nxbVar.getMeasuredWidth() > 0) {
            lxb lxbVar = this.c;
            if (lxbVar != null) {
                if (z) {
                    lxbVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = nxbVar.w1;
            int i2 = nxbVar.z1;
            int i3 = (i - i2) - i2;
            int M = gl.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new lxb(nxbVar, z2, str, i3, M, l, nxbVar.getMaxScrollDuration(), nxbVar.a1, nxbVar.b1, new ubb(this, (byte) 29));
        }
    }

    public final void b() {
        nxb nxbVar = this.l;
        ArrayList arrayList = nxbVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            fxb fxbVar = (fxb) arrayList.get(this.a);
            if (nxbVar.getMeasuredWidth() <= 0 || fxbVar != null) {
                return;
            }
            arrayList.set(this.a, new fxb(nxbVar, this.d, (nxbVar.getMeasuredWidth() - nxbVar.getPaddingLeft()) - nxbVar.getPaddingRight()));
        }
    }
}
