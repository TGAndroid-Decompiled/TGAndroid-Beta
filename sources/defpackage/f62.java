package defpackage;

import java.util.ArrayList;
public final class f62 implements l62 {
    public final byte a;
    public final g03 b;

    public f62(g03 g03Var, byte b) {
        this.a = b;
        this.b = g03Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        g03 g03Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = g03Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return ao8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = g03Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return ao8.g().f((String) arrayList2.get(0));
        }
    }
}
