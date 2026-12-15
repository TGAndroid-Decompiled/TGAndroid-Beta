package defpackage;

import java.util.ArrayList;
public final class op8 implements rv4 {
    public final byte a = 1;

    public op8() {
    }

    @Override
    public final Object invoke() {
        pha[] phaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (phaVarArr = (pha[]) arrayList.toArray(new pha[0])) == null) {
                    return xrd.a;
                }
                return phaVarArr;
            default:
                fnb fnbVar = fnb.a;
                return new ld6(cx8.a);
        }
    }

    public op8(pp8 pp8Var) {
    }
}
