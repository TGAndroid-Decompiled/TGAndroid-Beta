package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hr8 extends qb9 {
    public final aq8 c;

    public hr8(aq8 aq8Var) {
        this.c = aq8Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        aq8 aq8Var = this.c;
        ArrayList arrayList = aq8Var.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        jr8 jr8Var = (jr8) rc9Var.a;
        jr8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        jr8Var.s = true;
        jr8Var.a(!aq8Var.n3, false, false);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        jr8 jr8Var = new jr8(this.c, viewGroup.getContext());
        jr8Var.setLayoutParams(new dc9(-1, -2));
        return new rc9(jr8Var);
    }
}
