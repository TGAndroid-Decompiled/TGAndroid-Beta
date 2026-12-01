package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vq5 extends hh8 {
    public final ArrayList a;
    public final yq5 b;

    public vq5(yq5 yq5Var, ArrayList arrayList) {
        this.b = yq5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, pjc pjcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((rr6) this.a.get(0));
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xq5 xq5Var = this.b.b;
        if (xq5Var == null) {
            return null;
        }
        return xq5Var.getCloseIntoObject();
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
