package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class oq8 extends pb9 {
    public final ep8 c;

    public oq8(ep8 ep8Var) {
        this.c = ep8Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        ep8 ep8Var = this.c;
        ArrayList arrayList = ep8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        qq8 qq8Var = (qq8) vc9Var.a;
        qq8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        qq8Var.s = true;
        qq8Var.a(!ep8Var.k3, false, false);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        qq8 qq8Var = new qq8(this.c, viewGroup.getContext());
        qq8Var.setLayoutParams(new hc9(-1, -2));
        return new vc9(qq8Var);
    }
}
