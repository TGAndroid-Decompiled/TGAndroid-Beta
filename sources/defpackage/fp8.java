package defpackage;

import java.util.ArrayList;
public final class fp8 implements uw4 {
    public final byte a = 1;

    public fp8() {
    }

    @Override
    public final Object invoke() {
        uga[] ugaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (ugaVarArr = (uga[]) arrayList.toArray(new uga[0])) == null) {
                    return reg.a;
                }
                return ugaVarArr;
            default:
                flb flbVar = flb.a;
                return new pd6(sw8.a);
        }
    }

    public fp8(gp8 gp8Var) {
    }
}
