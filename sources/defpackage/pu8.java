package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class pu8 implements ly4, sd9, vg5 {
    public final su8 a;

    public pu8(su8 su8Var) {
        this.a = su8Var;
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
        su8 su8Var = this.a;
        if (i >= su8Var.r && i < su8Var.s) {
            if (su8Var.E) {
                su8Var.Z(Long.valueOf(su8Var.getMessagesController().z0.keyAt(i - su8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object l(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(svb.r1(0.12f, svb.x0(null, svb.p7, false)));
    }
}
