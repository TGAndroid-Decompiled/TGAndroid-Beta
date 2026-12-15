package defpackage;

import java.util.ArrayList;
public final class g42 implements m42 {
    public final byte a;
    public final yx2 b;

    public g42(yx2 yx2Var, byte b) {
        this.a = b;
        this.b = yx2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        yx2 yx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = yx2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return yf8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = yx2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return yf8.g().f((String) arrayList2.get(0));
        }
    }
}
