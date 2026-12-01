package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class fxb {
    public int a;
    public boolean b;
    public ixb c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final lm k;
    public final kxb l;

    public fxb(kxb kxbVar) {
        this.l = kxbVar;
        this.k = new lm(360L, kxbVar, q53.h);
    }

    public final void a(boolean z) {
        kxb kxbVar = this.l;
        if (kxbVar.getMeasuredWidth() > 0) {
            ixb ixbVar = this.c;
            if (ixbVar != null) {
                if (z) {
                    ixbVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = kxbVar.w1;
            int i2 = kxbVar.z1;
            int i3 = (i - i2) - i2;
            int M = gl.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new ixb(kxbVar, z2, str, i3, M, l, kxbVar.getMaxScrollDuration(), kxbVar.a1, kxbVar.b1, new cxb(this, (byte) 1));
        }
    }

    public final void b() {
        kxb kxbVar = this.l;
        ArrayList arrayList = kxbVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            dxb dxbVar = (dxb) arrayList.get(this.a);
            if (kxbVar.getMeasuredWidth() <= 0 || dxbVar != null) {
                return;
            }
            arrayList.set(this.a, new dxb(kxbVar, this.d, (kxbVar.getMeasuredWidth() - kxbVar.getPaddingLeft()) - kxbVar.getPaddingRight()));
        }
    }
}
