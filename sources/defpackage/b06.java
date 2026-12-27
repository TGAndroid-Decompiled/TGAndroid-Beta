package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class b06 extends st8 {
    public final ArrayList a;
    public final e06 b;

    public b06(e06 e06Var, ArrayList arrayList) {
        this.b = e06Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((t17) this.a.get(0));
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        d06 d06Var = this.b.b;
        if (d06Var == null) {
            return null;
        }
        return d06Var.getCloseIntoObject();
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
