package defpackage;

import java.util.ArrayList;
public final class u32 implements a42 {
    public final byte a;
    public final ow2 b;

    public u32(ow2 ow2Var, byte b) {
        this.a = b;
        this.b = ow2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        ow2 ow2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ow2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return o98.f().e((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = ow2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return o98.f().e((String) arrayList2.get(0));
        }
    }
}
