package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tu8 extends zf9 {
    public final it8 c;

    public tu8(it8 it8Var) {
        this.c = it8Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        it8 it8Var = this.c;
        ArrayList arrayList = it8Var.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        vu8 vu8Var = (vu8) bh9Var.a;
        vu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        vu8Var.s = true;
        vu8Var.a(!it8Var.l3, false, false);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        vu8 vu8Var = new vu8(this.c, viewGroup.getContext());
        vu8Var.setLayoutParams(new ng9(-1, -2));
        return new bh9(vu8Var);
    }
}
