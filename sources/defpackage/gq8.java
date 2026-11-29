package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class gq8 implements fw4, k99, ge5 {
    public final iq8 a;

    public gq8(iq8 iq8Var) {
        this.a = iq8Var;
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
        iq8 iq8Var = this.a;
        if (i >= iq8Var.r && i < iq8Var.s) {
            if (iq8Var.E) {
                iq8Var.Z(Long.valueOf(iq8Var.getMessagesController().x0.keyAt(i - iq8Var.r)), view);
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
        return Integer.valueOf(brb.p1(0.12f, brb.w0(null, brb.p7, false)));
    }
}
