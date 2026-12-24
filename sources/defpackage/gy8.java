package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class gy8 implements kz4, rh9, kj5 {
    public final iy8 a;

    public gy8(iy8 iy8Var) {
        this.a = iy8Var;
    }

    @Override
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.a0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        iy8 iy8Var = this.a;
        if (i >= iy8Var.r && i < iy8Var.s) {
            if (iy8Var.E) {
                iy8Var.Z(Long.valueOf(iy8Var.getMessagesController().z0.keyAt(i - iy8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object k(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(p0c.p1(0.12f, p0c.v0(null, p0c.j7, false)));
    }
}
