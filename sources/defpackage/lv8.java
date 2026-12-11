package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class lv8 implements ny4, oe9, zh5 {
    public final ov8 a;

    public lv8(ov8 ov8Var) {
        this.a = ov8Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.b0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        ov8 ov8Var = this.a;
        if (i >= ov8Var.r && i < ov8Var.s) {
            if (ov8Var.E) {
                ov8Var.a0(Long.valueOf(ov8Var.getMessagesController().z0.keyAt(i - ov8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(jwb.r1(0.12f, jwb.x0(null, jwb.p7, false)));
    }
}
