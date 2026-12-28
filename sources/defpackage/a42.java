package defpackage;

import java.util.ArrayList;
public final class a42 implements g42 {
    public final byte a;
    public final ex2 b;

    public a42(ex2 ex2Var, byte b) {
        this.a = b;
        this.b = ex2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        ex2 ex2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ex2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return sf8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = ex2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return sf8.g().f((String) arrayList2.get(0));
        }
    }
}
