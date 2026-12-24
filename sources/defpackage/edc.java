package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class edc {
    public int a;
    public boolean b;
    public idc c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final io k;
    public final kdc l;

    public edc(kdc kdcVar) {
        this.l = kdcVar;
        this.k = new io(360L, kdcVar, m93.h);
    }

    public final void a(boolean z) {
        kdc kdcVar = this.l;
        if (kdcVar.getMeasuredWidth() > 0) {
            idc idcVar = this.c;
            if (idcVar != null) {
                if (z) {
                    idcVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = kdcVar.H1;
            int i2 = kdcVar.K1;
            int i3 = (i - i2) - i2;
            int M = cn.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new idc(kdcVar, z2, str, i3, M, l, kdcVar.getMaxScrollDuration(), kdcVar.d1, kdcVar.e1, new vub(this, (byte) 22));
        }
    }

    public final void b() {
        kdc kdcVar = this.l;
        ArrayList arrayList = kdcVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            cdc cdcVar = (cdc) arrayList.get(this.a);
            if (kdcVar.getMeasuredWidth() <= 0 || cdcVar != null) {
                return;
            }
            arrayList.set(this.a, new cdc(kdcVar, this.d, (kdcVar.getMeasuredWidth() - kdcVar.getPaddingLeft()) - kdcVar.getPaddingRight()));
        }
    }
}
