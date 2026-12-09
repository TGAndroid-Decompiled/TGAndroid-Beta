package defpackage;

import java.util.ArrayList;
public final class uo8 implements dv4 {
    public final byte a = 1;

    public uo8() {
    }

    @Override
    public final Object invoke() {
        oga[] ogaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (ogaVarArr = (oga[]) arrayList.toArray(new oga[0])) == null) {
                    return aqd.a;
                }
                return ogaVarArr;
            default:
                olb olbVar = olb.a;
                return new nc6(iw8.a);
        }
    }

    public uo8(vo8 vo8Var) {
    }
}
