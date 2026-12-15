package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class kw8 implements bz4, qf9, ui5 {
    public final nw8 a;

    public kw8(nw8 nw8Var) {
        this.a = nw8Var;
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
        nw8 nw8Var = this.a;
        if (i >= nw8Var.r && i < nw8Var.s) {
            if (nw8Var.E) {
                nw8Var.a0(Long.valueOf(nw8Var.getMessagesController().z0.keyAt(i - nw8Var.r)), view);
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
        return Integer.valueOf(vxb.p1(0.12f, vxb.v0(null, vxb.j7, false)));
    }
}
