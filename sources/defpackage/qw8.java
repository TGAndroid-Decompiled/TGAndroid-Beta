package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qw8 extends ai9 {
    public final fv8 c;

    public qw8(fv8 fv8Var) {
        this.c = fv8Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        fv8 fv8Var = this.c;
        ArrayList arrayList = fv8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        sw8 sw8Var = (sw8) cj9Var.a;
        sw8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        sw8Var.s = true;
        sw8Var.a(!fv8Var.k3, false, false);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        sw8 sw8Var = new sw8(this.c, viewGroup.getContext());
        sw8Var.setLayoutParams(new oi9(-1, -2));
        return new cj9(sw8Var);
    }
}
