package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class hr8 implements fw4, ha9, oe5 {
    public final jr8 a;

    public hr8(jr8 jr8Var) {
        this.a = jr8Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.Z();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        jr8 jr8Var = this.a;
        if (i >= jr8Var.r && i < jr8Var.s) {
            if (jr8Var.E) {
                jr8Var.Y(Long.valueOf(jr8Var.getMessagesController().x0.keyAt(i - jr8Var.r)), view);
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
        return Integer.valueOf(xrb.p1(0.12f, xrb.w0(null, xrb.p7, false)));
    }
}
