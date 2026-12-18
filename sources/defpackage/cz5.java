package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cz5 extends js8 {
    public final ArrayList a;
    public final fz5 b;

    public cz5(fz5 fz5Var, ArrayList arrayList) {
        this.b = fz5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((p07) this.a.get(0));
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ez5 ez5Var = this.b.b;
        if (ez5Var == null) {
            return null;
        }
        return ez5Var.getCloseIntoObject();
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
