package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
public final class ai1 implements tjf {
    public final ti1 a;
    public final int b;
    public final View c;

    public ai1(ti1 ti1Var, int i, View view) {
        this.a = ti1Var;
        this.b = i;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        nxc nxcVar = (nxc) obj3;
        ti1 ti1Var = this.a;
        int i = ti1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            ti1Var.n = l.longValue();
            ti1Var.p1(true);
        } else if (i2 == ti1Var.g0) {
            ti1Var.x = l.longValue();
            ti1Var.q1();
        } else if (i2 == ti1Var.j0) {
            if (l.longValue() == 0) {
                ti1Var.H = null;
            } else if (nxcVar != null) {
                twb q0 = gg7.q0(nxcVar);
                if (num != null) {
                    q0.flags |= 1;
                    q0.until = num.intValue();
                }
                ti1Var.H = q0;
                ti1Var.s = -1;
                ti1Var.x = 0L;
            } else {
                ?? tLObject = new TLObject();
                tLObject.document_id = l.longValue();
                if (num != null) {
                    tLObject.flags |= 1;
                    tLObject.until = num.intValue();
                }
                ti1Var.H = tLObject;
            }
            ti1Var.q1();
        }
        ti1Var.m1(true);
        ii1 ii1Var = (ii1) this.c;
        long longValue = l.longValue();
        if (nxcVar != null) {
            z = true;
        } else {
            z = false;
        }
        ii1Var.c(longValue, z, true);
        ti1Var.o1(true);
    }
}
