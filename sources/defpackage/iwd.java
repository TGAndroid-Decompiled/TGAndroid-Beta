package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class iwd {
    public int a;
    public boolean b;
    public mwd c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final go k;
    public final owd l;

    public iwd(owd owdVar) {
        this.l = owdVar;
        this.k = new go(360L, owdVar, d93.h);
    }

    public final void a(boolean z) {
        owd owdVar = this.l;
        if (owdVar.getMeasuredWidth() > 0) {
            mwd mwdVar = this.c;
            if (mwdVar != null) {
                if (z) {
                    mwdVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = owdVar.H1;
            int i2 = owdVar.K1;
            int i3 = (i - i2) - i2;
            int M = an.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new mwd(owdVar, z2, str, i3, M, l, owdVar.getMaxScrollDuration(), owdVar.d1, owdVar.e1, new oub(this, (byte) 22));
        }
    }

    public final void b() {
        owd owdVar = this.l;
        ArrayList arrayList = owdVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            gwd gwdVar = (gwd) arrayList.get(this.a);
            if (owdVar.getMeasuredWidth() <= 0 || gwdVar != null) {
                return;
            }
            arrayList.set(this.a, new gwd(owdVar, this.d, (owdVar.getMeasuredWidth() - owdVar.getPaddingLeft()) - owdVar.getPaddingRight()));
        }
    }
}
