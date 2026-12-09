package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jt5 extends xk8 {
    public final ArrayList a;
    public final mt5 b;

    public jt5(mt5 mt5Var, ArrayList arrayList) {
        this.b = mt5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((hu6) this.a.get(0));
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lt5 lt5Var = this.b.b;
        if (lt5Var == null) {
            return null;
        }
        return lt5Var.getCloseIntoObject();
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
