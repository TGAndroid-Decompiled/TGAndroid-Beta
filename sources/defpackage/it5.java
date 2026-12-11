package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class it5 extends nk8 {
    public final ArrayList a;
    public final lt5 b;

    public it5(lt5 lt5Var, ArrayList arrayList) {
        this.b = lt5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((vt6) this.a.get(0));
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        kt5 kt5Var = this.b.b;
        if (kt5Var == null) {
            return null;
        }
        return kt5Var.getCloseIntoObject();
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
