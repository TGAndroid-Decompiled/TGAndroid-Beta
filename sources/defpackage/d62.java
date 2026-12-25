package defpackage;

import java.util.ArrayList;
public final class d62 implements j62 {
    public final byte a;
    public final e03 b;

    public d62(e03 e03Var, byte b) {
        this.a = b;
        this.b = e03Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        e03 e03Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = e03Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return an8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = e03Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return an8.g().f((String) arrayList2.get(0));
        }
    }
}
