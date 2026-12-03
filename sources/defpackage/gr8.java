package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gr8 extends kc9 {
    public final wp8 c;

    public gr8(wp8 wp8Var) {
        this.c = wp8Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        wp8 wp8Var = this.c;
        ArrayList arrayList = wp8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        ir8 ir8Var = (ir8) od9Var.a;
        ir8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        ir8Var.s = true;
        ir8Var.a(!wp8Var.k3, false, false);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        ir8 ir8Var = new ir8(this.c, viewGroup.getContext());
        ir8Var.setLayoutParams(new ad9(-1, -2));
        return new od9(ir8Var);
    }
}
