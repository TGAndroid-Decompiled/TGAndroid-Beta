package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sq8 extends tb9 {
    public final ip8 c;

    public sq8(ip8 ip8Var) {
        this.c = ip8Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        ip8 ip8Var = this.c;
        ArrayList arrayList = ip8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        uq8 uq8Var = (uq8) zc9Var.a;
        uq8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        uq8Var.s = true;
        uq8Var.a(!ip8Var.k3, false, false);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        uq8 uq8Var = new uq8(this.c, viewGroup.getContext());
        uq8Var.setLayoutParams(new lc9(-1, -2));
        return new zc9(uq8Var);
    }
}
