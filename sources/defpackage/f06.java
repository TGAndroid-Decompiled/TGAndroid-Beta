package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f06 extends ws8 {
    public final ArrayList a;
    public final i06 b;

    public f06(i06 i06Var, ArrayList arrayList) {
        this.b = i06Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((l17) this.a.get(0));
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        h06 h06Var = this.b.b;
        if (h06Var == null) {
            return null;
        }
        return h06Var.getCloseIntoObject();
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
