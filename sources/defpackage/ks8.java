package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class ks8 implements cx4, jb9, nf5 {
    public final ns8 a;

    public ks8(ns8 ns8Var) {
        this.a = ns8Var;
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
    public final boolean c(int i, View view) {
        ns8 ns8Var = this.a;
        if (i >= ns8Var.r && i < ns8Var.s) {
            if (ns8Var.E) {
                ns8Var.Y(Long.valueOf(ns8Var.getMessagesController().x0.keyAt(i - ns8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object i(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(ctb.p1(0.12f, ctb.w0(null, ctb.p7, false)));
    }
}
