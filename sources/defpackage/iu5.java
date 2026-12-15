package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class iu5 extends ul8 {
    public final ArrayList a;
    public final lu5 b;

    public iu5(lu5 lu5Var, ArrayList arrayList) {
        this.b = lu5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((wu6) this.a.get(0));
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ku5 ku5Var = this.b.b;
        if (ku5Var == null) {
            return null;
        }
        return ku5Var.getCloseIntoObject();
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
