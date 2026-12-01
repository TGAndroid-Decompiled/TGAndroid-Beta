package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rq8 extends sb9 {
    public final hp8 c;

    public rq8(hp8 hp8Var) {
        this.c = hp8Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        hp8 hp8Var = this.c;
        ArrayList arrayList = hp8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        tq8 tq8Var = (tq8) yc9Var.a;
        tq8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        tq8Var.s = true;
        tq8Var.a(!hp8Var.k3, false, false);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        tq8 tq8Var = new tq8(this.c, viewGroup.getContext());
        tq8Var.setLayoutParams(new kc9(-1, -2));
        return new yc9(tq8Var);
    }
}
