package defpackage;

import java.util.ArrayList;
public final class dm8 implements fu4 {
    public final byte a = 1;

    public dm8() {
    }

    @Override
    public final Object invoke() {
        hca[] hcaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (hcaVarArr = (hca[]) arrayList.toArray(new hca[0])) == null) {
                    return bqg.a;
                }
                return hcaVarArr;
            default:
                wfb wfbVar = wfb.a;
                return new fa6(jt8.a);
        }
    }

    public dm8(em8 em8Var) {
    }
}
