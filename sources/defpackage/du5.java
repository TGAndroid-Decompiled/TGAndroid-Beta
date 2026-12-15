package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class du5 extends ol8 {
    public final ArrayList a;
    public final gu5 b;

    public du5(gu5 gu5Var, ArrayList arrayList) {
        this.b = gu5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((qu6) this.a.get(0));
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        fu5 fu5Var = this.b.b;
        if (fu5Var == null) {
            return null;
        }
        return fu5Var.getCloseIntoObject();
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
