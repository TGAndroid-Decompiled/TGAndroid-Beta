package defpackage;

import java.util.ArrayList;
public final class i52 implements o52 {
    public final byte a;
    public final dz2 b;

    public i52(dz2 dz2Var, byte b) {
        this.a = b;
        this.b = dz2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        dz2 dz2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = dz2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return om8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = dz2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return om8.g().f((String) arrayList2.get(0));
        }
    }
}
