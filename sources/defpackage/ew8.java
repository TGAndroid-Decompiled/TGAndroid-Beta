package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class ew8 implements f05, af9, ej5 {
    public final gw8 a;

    public ew8(gw8 gw8Var) {
        this.a = gw8Var;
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
    public final boolean f(int i, View view) {
        gw8 gw8Var = this.a;
        if (i >= gw8Var.r && i < gw8Var.s) {
            if (gw8Var.H) {
                gw8Var.h0(Long.valueOf(gw8Var.getMessagesController().C0.keyAt(i - gw8Var.r)), view);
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
        return Integer.valueOf(aje.q1(0.12f, aje.v0(null, aje.j7, false)));
    }
}
