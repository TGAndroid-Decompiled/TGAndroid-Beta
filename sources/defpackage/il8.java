package defpackage;

import java.util.ArrayList;
public final class il8 implements rt4 {
    public final byte a = 1;

    public il8() {
    }

    @Override
    public final Object invoke() {
        lda[] ldaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null || (ldaVarArr = (lda[]) arrayList.toArray(new lda[0])) == null) {
                    return mmd.a;
                }
                return ldaVarArr;
            default:
                dib dibVar = dib.a;
                return new y96(ys8.a);
        }
    }

    public il8(jl8 jl8Var) {
    }
}
