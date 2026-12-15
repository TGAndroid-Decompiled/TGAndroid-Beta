package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fu5 extends rl8 {
    public final ArrayList a;
    public final iu5 b;

    public fu5(iu5 iu5Var, ArrayList arrayList) {
        this.b = iu5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((tu6) this.a.get(0));
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hu5 hu5Var = this.b.b;
        if (hu5Var == null) {
            return null;
        }
        return hu5Var.getCloseIntoObject();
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
