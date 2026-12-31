package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class ize {
    public int a;
    public boolean b;
    public mze c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final un k;
    public final oze l;

    public ize(oze ozeVar) {
        this.l = ozeVar;
        this.k = new un(360L, ozeVar, t43.h);
    }

    public final void a(boolean z) {
        oze ozeVar = this.l;
        if (ozeVar.getMeasuredWidth() > 0) {
            mze mzeVar = this.c;
            if (mzeVar != null) {
                if (z) {
                    mzeVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = ozeVar.H1;
            int i2 = ozeVar.K1;
            int i3 = (i - i2) - i2;
            int M = pm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new mze(ozeVar, z2, str, i3, M, l, ozeVar.getMaxScrollDuration(), ozeVar.d1, ozeVar.e1, new ocb(this, (byte) 24));
        }
    }

    public final void b() {
        oze ozeVar = this.l;
        ArrayList arrayList = ozeVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            gze gzeVar = (gze) arrayList.get(this.a);
            if (ozeVar.getMeasuredWidth() <= 0 || gzeVar != null) {
                return;
            }
            arrayList.set(this.a, new gze(ozeVar, this.d, (ozeVar.getMeasuredWidth() - ozeVar.getPaddingLeft()) - ozeVar.getPaddingRight()));
        }
    }
}
