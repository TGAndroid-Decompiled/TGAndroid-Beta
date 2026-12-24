package defpackage;

import java.util.ArrayList;
public final class ux8 implements a15 {
    public final byte a = 1;

    public ux8() {
    }

    @Override
    public final Object invoke() {
        fra[] fraVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (fraVarArr = (fra[]) arrayList.toArray(new fra[0])) == null) {
                    return z4e.a;
                }
                return fraVarArr;
            default:
                axb axbVar = axb.a;
                return new ak6(l59.a);
        }
    }

    public ux8(vx8 vx8Var) {
    }
}
