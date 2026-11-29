package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rp5 extends if8 {
    public final ArrayList a;
    public final up5 b;

    public rp5(up5 up5Var, ArrayList arrayList) {
        this.b = up5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((lq6) this.a.get(0));
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        tp5 tp5Var = this.b.b;
        if (tp5Var == null) {
            return null;
        }
        return tp5Var.getCloseIntoObject();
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
