package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class j06 extends wt8 {
    public final ArrayList a;
    public final m06 b;

    public j06(m06 m06Var, ArrayList arrayList) {
        this.b = m06Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((a27) this.a.get(0));
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        l06 l06Var = this.b.b;
        if (l06Var == null) {
            return null;
        }
        return l06Var.getCloseIntoObject();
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
