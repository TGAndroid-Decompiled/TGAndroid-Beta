package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class ow8 implements ez4, uf9, xi5 {
    public final rw8 a;

    public ow8(rw8 rw8Var) {
        this.a = rw8Var;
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
        rw8 rw8Var = this.a;
        if (i >= rw8Var.r && i < rw8Var.s) {
            if (rw8Var.E) {
                rw8Var.a0(Long.valueOf(rw8Var.getMessagesController().z0.keyAt(i - rw8Var.r)), view);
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
        return Integer.valueOf(eyb.p1(0.12f, eyb.v0(null, eyb.j7, false)));
    }
}
