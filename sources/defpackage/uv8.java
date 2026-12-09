package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class uv8 implements py4, xe9, zh5 {
    public final xv8 a;

    public uv8(xv8 xv8Var) {
        this.a = xv8Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.a0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        xv8 xv8Var = this.a;
        if (i >= xv8Var.r && i < xv8Var.s) {
            if (xv8Var.E) {
                xv8Var.Z(Long.valueOf(xv8Var.getMessagesController().z0.keyAt(i - xv8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object h(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(nwb.r1(0.12f, nwb.x0(null, nwb.p7, false)));
    }
}
