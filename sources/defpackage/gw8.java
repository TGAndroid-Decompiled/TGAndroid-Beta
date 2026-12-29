package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gw8 extends bh9 {
    public final xu8 c;

    public gw8(xu8 xu8Var) {
        this.c = xu8Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        xu8 xu8Var = this.c;
        ArrayList arrayList = xu8Var.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        iw8 iw8Var = (iw8) ci9Var.a;
        iw8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        iw8Var.s = true;
        iw8Var.a(!xu8Var.n3, false, false);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        iw8 iw8Var = new iw8(this.c, viewGroup.getContext());
        iw8Var.setLayoutParams(new oh9(-1, -2));
        return new ci9(iw8Var);
    }
}
