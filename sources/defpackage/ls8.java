package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class ls8 implements bx4, kb9, mf5 {
    public final os8 a;

    public ls8(os8 os8Var) {
        this.a = os8Var;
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
        os8 os8Var = this.a;
        if (i >= os8Var.r && i < os8Var.s) {
            if (os8Var.E) {
                os8Var.Z(Long.valueOf(os8Var.getMessagesController().x0.keyAt(i - os8Var.r)), view);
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
        return Integer.valueOf(etb.p1(0.12f, etb.w0(null, etb.p7, false)));
    }
}
