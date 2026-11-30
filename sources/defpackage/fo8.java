package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fo8 extends k99 {
    public final um8 c;

    public fo8(um8 um8Var) {
        this.c = um8Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        um8 um8Var = this.c;
        ArrayList arrayList = um8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        ho8 ho8Var = (ho8) na9Var.a;
        ho8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        ho8Var.s = true;
        ho8Var.a(!um8Var.k3, false, false);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        ho8 ho8Var = new ho8(this.c, viewGroup.getContext());
        ho8Var.setLayoutParams(new z99(-1, -2));
        return new na9(ho8Var);
    }
}
