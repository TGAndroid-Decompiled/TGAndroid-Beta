package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gu5 extends sl8 {
    public final ArrayList a;
    public final ju5 b;

    public gu5(ju5 ju5Var, ArrayList arrayList) {
        this.b = ju5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((uu6) this.a.get(0));
    }

    @Override
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        iu5 iu5Var = this.b.b;
        if (iu5Var == null) {
            return null;
        }
        return iu5Var.getCloseIntoObject();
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
