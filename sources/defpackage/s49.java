package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class s49 implements g45, eo9, qo5 {
    public final u49 a;

    public s49(u49 u49Var) {
        this.a = u49Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.i0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        u49 u49Var = this.a;
        if (i >= u49Var.r && i < u49Var.s) {
            if (u49Var.H) {
                u49Var.h0(Long.valueOf(u49Var.getMessagesController().C0.keyAt(i - u49Var.r)), view);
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
        return Integer.valueOf(ord.q1(0.12f, ord.v0(null, ord.j7, false)));
    }
}
