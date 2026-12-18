package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class j39 implements h35, rm9, sn5 {
    public final m39 a;

    public j39(m39 m39Var) {
        this.a = m39Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.h0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        m39 m39Var = this.a;
        if (i >= m39Var.r && i < m39Var.s) {
            if (m39Var.H) {
                m39Var.g0(Long.valueOf(m39Var.getMessagesController().C0.keyAt(i - m39Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object m(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(j6c.p1(0.12f, j6c.v0(null, j6c.j7, false)));
    }
}
