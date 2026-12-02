package defpackage;

import java.util.ArrayList;
public final class b42 implements h42 {
    public final byte a;
    public final fx2 b;

    public b42(fx2 fx2Var, byte b) {
        this.a = b;
        this.b = fx2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        fx2 fx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = fx2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return fc8.f().e((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = fx2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return fc8.f().e((String) arrayList2.get(0));
        }
    }
}
