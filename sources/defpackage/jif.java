package defpackage;

import java.util.ArrayList;
public abstract class jif {
    public static final void a(int i, int i2, opa opaVar) {
        opaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(opaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new ss7(opaVar.a(), arrayList);
    }
}
