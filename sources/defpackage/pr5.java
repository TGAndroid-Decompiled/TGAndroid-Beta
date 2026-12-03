package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pr5 extends ai8 {
    public final ArrayList a;
    public final sr5 b;

    public pr5(sr5 sr5Var, ArrayList arrayList) {
        this.b = sr5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ks6) this.a.get(0));
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rr5 rr5Var = this.b.b;
        if (rr5Var == null) {
            return null;
        }
        return rr5Var.getCloseIntoObject();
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
