package defpackage;

import java.util.ArrayList;
public final class g42 implements m42 {
    public final byte a;
    public final mx2 b;

    public g42(mx2 mx2Var, byte b) {
        this.a = b;
        this.b = mx2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        mx2 mx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = mx2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return qe8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = mx2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return qe8.g().f((String) arrayList2.get(0));
        }
    }
}
