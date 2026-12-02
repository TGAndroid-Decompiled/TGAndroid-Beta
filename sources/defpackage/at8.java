package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class at8 implements wx4, cc9, hg5 {
    public final dt8 a;

    public at8(dt8 dt8Var) {
        this.a = dt8Var;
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
    public final boolean c(int i, View view) {
        dt8 dt8Var = this.a;
        if (i >= dt8Var.r && i < dt8Var.s) {
            if (dt8Var.E) {
                dt8Var.Z(Long.valueOf(dt8Var.getMessagesController().x0.keyAt(i - dt8Var.r)), view);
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
        return Integer.valueOf(xtb.p1(0.12f, xtb.w0(null, xtb.p7, false)));
    }
}
