package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vo5 extends ye8 {
    public final ArrayList a;
    public final yo5 b;

    public vo5(yo5 yo5Var, ArrayList arrayList) {
        this.b = yo5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((rp6) this.a.get(0));
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xo5 xo5Var = this.b.b;
        if (xo5Var == null) {
            return null;
        }
        return xo5Var.getCloseIntoObject();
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
