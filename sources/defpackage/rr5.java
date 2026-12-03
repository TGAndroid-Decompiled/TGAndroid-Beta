package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rr5 extends bi8 {
    public final ArrayList a;
    public final ur5 b;

    public rr5(ur5 ur5Var, ArrayList arrayList) {
        this.b = ur5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ms6) this.a.get(0));
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        tr5 tr5Var = this.b.b;
        if (tr5Var == null) {
            return null;
        }
        return tr5Var.getCloseIntoObject();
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
