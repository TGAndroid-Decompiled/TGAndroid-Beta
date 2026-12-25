package defpackage;

import java.util.ArrayList;
public final class uw8 implements y05 {
    public final byte a = 1;

    public uw8() {
    }

    @Override
    public final Object invoke() {
        fqa[] fqaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (fqaVarArr = (fqa[]) arrayList.toArray(new fqa[0])) == null) {
                    return r3e.a;
                }
                return fqaVarArr;
            default:
                cwb cwbVar = cwb.a;
                return new yj6(m49.a);
        }
    }

    public uw8(vw8 vw8Var) {
    }
}
