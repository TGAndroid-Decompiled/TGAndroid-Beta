package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nu5 extends zm8 {
    public final ArrayList a;
    public final qu5 b;

    public nu5(qu5 qu5Var, ArrayList arrayList) {
        this.b = qu5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((bw6) this.a.get(0));
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        pu5 pu5Var = this.b.b;
        if (pu5Var == null) {
            return null;
        }
        return pu5Var.getCloseIntoObject();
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
