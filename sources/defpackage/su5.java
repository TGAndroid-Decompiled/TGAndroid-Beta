package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class su5 extends kn8 {
    public final ArrayList a;
    public final vu5 b;

    public su5(vu5 vu5Var, ArrayList arrayList) {
        this.b = vu5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((xv6) this.a.get(0));
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        uu5 uu5Var = this.b.b;
        if (uu5Var == null) {
            return null;
        }
        return uu5Var.getCloseIntoObject();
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
