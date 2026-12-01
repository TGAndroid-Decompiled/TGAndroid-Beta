package defpackage;

import java.util.ArrayList;
public final class o32 implements u32 {
    public final byte a;
    public final mw2 b;

    public o32(mw2 mw2Var, byte b) {
        this.a = b;
        this.b = mw2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        mw2 mw2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = mw2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return ob8.f().e((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = mw2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return ob8.f().e((String) arrayList2.get(0));
        }
    }
}
