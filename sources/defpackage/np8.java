package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class np8 extends qa9 {
    public final co8 c;

    public np8(co8 co8Var) {
        this.c = co8Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        co8 co8Var = this.c;
        ArrayList arrayList = co8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        pp8 pp8Var = (pp8) ub9Var.a;
        pp8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        pp8Var.s = true;
        pp8Var.a(!co8Var.k3, false, false);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        pp8 pp8Var = new pp8(this.c, viewGroup.getContext());
        pp8Var.setLayoutParams(new gb9(-1, -2));
        return new ub9(pp8Var);
    }
}
