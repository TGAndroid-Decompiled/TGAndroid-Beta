package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class qw8 implements gz4, wf9, zi5 {
    public final tw8 a;

    public qw8(tw8 tw8Var) {
        this.a = tw8Var;
    }

    @Override
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.b0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        tw8 tw8Var = this.a;
        if (i >= tw8Var.r && i < tw8Var.s) {
            if (tw8Var.E) {
                tw8Var.a0(Long.valueOf(tw8Var.getMessagesController().z0.keyAt(i - tw8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object n(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(gyb.p1(0.12f, gyb.v0(null, gyb.j7, false)));
    }
}
