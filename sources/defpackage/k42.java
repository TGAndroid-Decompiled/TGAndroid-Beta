package defpackage;

import java.util.ArrayList;
public final class k42 implements q42 {
    public final byte a;
    public final px2 b;

    public k42(px2 px2Var, byte b) {
        this.a = b;
        this.b = px2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        px2 px2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = px2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return ze8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = px2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return ze8.g().f((String) arrayList2.get(0));
        }
    }
}
