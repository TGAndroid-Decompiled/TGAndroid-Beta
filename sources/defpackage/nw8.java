package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class nw8 implements dz4, tf9, wi5 {
    public final qw8 a;

    public nw8(qw8 qw8Var) {
        this.a = qw8Var;
    }

    @Override
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.b0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        qw8 qw8Var = this.a;
        if (i >= qw8Var.r && i < qw8Var.s) {
            if (qw8Var.E) {
                qw8Var.a0(Long.valueOf(qw8Var.getMessagesController().z0.keyAt(i - qw8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object n(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(cyb.p1(0.12f, cyb.v0(null, cyb.j7, false)));
    }
}
