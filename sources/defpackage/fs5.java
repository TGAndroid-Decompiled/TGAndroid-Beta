package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fs5 extends qj8 {
    public final ArrayList a;
    public final is5 b;

    public fs5(is5 is5Var, ArrayList arrayList) {
        this.b = is5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ct6) this.a.get(0));
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hs5 hs5Var = this.b.b;
        if (hs5Var == null) {
            return null;
        }
        return hs5Var.getCloseIntoObject();
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }
}
