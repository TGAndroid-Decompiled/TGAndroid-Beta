package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class er5 extends ei8 {
    public final ArrayList a;
    public final hr5 b;

    public er5(hr5 hr5Var, ArrayList arrayList) {
        this.b = hr5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ds6) this.a.get(0));
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gr5 gr5Var = this.b.b;
        if (gr5Var == null) {
            return null;
        }
        return gr5Var.getCloseIntoObject();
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
