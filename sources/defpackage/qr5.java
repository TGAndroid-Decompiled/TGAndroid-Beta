package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qr5 extends bi8 {
    public final ArrayList a;
    public final tr5 b;

    public qr5(tr5 tr5Var, ArrayList arrayList) {
        this.b = tr5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ls6) this.a.get(0));
    }

    @Override
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        sr5 sr5Var = this.b.b;
        if (sr5Var == null) {
            return null;
        }
        return sr5Var.getCloseIntoObject();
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
