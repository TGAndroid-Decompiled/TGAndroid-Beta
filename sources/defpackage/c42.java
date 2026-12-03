package defpackage;

import java.util.ArrayList;
public final class c42 implements i42 {
    public final byte a;
    public final gx2 b;

    public c42(gx2 gx2Var, byte b) {
        this.a = b;
        this.b = gx2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        gx2 gx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = gx2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return fc8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = gx2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return fc8.g().f((String) arrayList2.get(0));
        }
    }
}
