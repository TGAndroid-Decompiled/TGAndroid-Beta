package defpackage;

import java.util.ArrayList;
public abstract class r1f {
    public static final void a(int i, int i2, mda mdaVar) {
        mdaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(mdaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new uj7(mdaVar.a(), arrayList);
    }
}
