package defpackage;

import java.util.ArrayList;
public final class g42 implements m42 {
    public final byte a;
    public final kx2 b;

    public g42(kx2 kx2Var, byte b) {
        this.a = b;
        this.b = kx2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        kx2 kx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = kx2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return ud8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = kx2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return ud8.g().f((String) arrayList2.get(0));
        }
    }
}
