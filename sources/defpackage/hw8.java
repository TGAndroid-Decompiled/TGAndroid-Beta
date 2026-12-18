package defpackage;

import java.util.ArrayList;
public final class hw8 implements vz4 {
    public final byte a = 1;

    public hw8() {
    }

    @Override
    public final Object invoke() {
        opa[] opaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (opaVarArr = (opa[]) arrayList.toArray(new opa[0])) == null) {
                    return l2e.a;
                }
                return opaVarArr;
            default:
                zub zubVar = zub.a;
                return new ri6(x39.a);
        }
    }

    public hw8(iw8 iw8Var) {
    }
}
