package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class no8 extends t99 {
    public final dn8 c;

    public no8(dn8 dn8Var) {
        this.c = dn8Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        dn8 dn8Var = this.c;
        ArrayList arrayList = dn8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        po8 po8Var = (po8) xa9Var.a;
        po8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        po8Var.s = true;
        po8Var.a(!dn8Var.k3, false, false);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        po8 po8Var = new po8(this.c, viewGroup.getContext());
        po8Var.setLayoutParams(new ja9(-1, -2));
        return new xa9(po8Var);
    }
}
