package defpackage;

import java.util.ArrayList;
public final class fl8 implements qt4 {
    public final byte a = 1;

    public fl8() {
    }

    @Override
    public final Object invoke() {
        ida[] idaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (idaVarArr = (ida[]) arrayList.toArray(new ida[0])) == null) {
                    return jmd.a;
                }
                return idaVarArr;
            default:
                aib aibVar = aib.a;
                return new y96(vs8.a);
        }
    }

    public fl8(gl8 gl8Var) {
    }
}
