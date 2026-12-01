package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class hs8 implements bx4, gb9, mf5 {
    public final ks8 a;

    public hs8(ks8 ks8Var) {
        this.a = ks8Var;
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
        ks8 ks8Var = this.a;
        if (i >= ks8Var.r && i < ks8Var.s) {
            if (ks8Var.E) {
                ks8Var.Y(Long.valueOf(ks8Var.getMessagesController().x0.keyAt(i - ks8Var.r)), view);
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
        return Integer.valueOf(zsb.p1(0.12f, zsb.w0(null, zsb.p7, false)));
    }
}
