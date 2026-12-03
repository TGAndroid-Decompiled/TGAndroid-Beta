package defpackage;

import java.util.ArrayList;
public abstract class o2f {
    public static final void a(int i, int i2, aea aeaVar) {
        aeaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(aeaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new nk7(aeaVar.a(), arrayList);
    }
}
