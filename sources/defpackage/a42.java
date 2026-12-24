package defpackage;

import java.util.ArrayList;
public final class a42 implements g42 {
    public final byte a;
    public final vx2 b;

    public a42(vx2 vx2Var, byte b) {
        this.a = b;
        this.b = vx2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        vx2 vx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = vx2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return mh8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = vx2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return mh8.g().f((String) arrayList2.get(0));
        }
    }
}
