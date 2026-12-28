package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lu5 extends hl8 {
    public final ArrayList a;
    public final ou5 b;

    public lu5(ou5 ou5Var, ArrayList arrayList) {
        this.b = ou5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((uu6) this.a.get(0));
    }

    @Override
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        nu5 nu5Var = this.b.b;
        if (nu5Var == null) {
            return null;
        }
        return nu5Var.getCloseIntoObject();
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
