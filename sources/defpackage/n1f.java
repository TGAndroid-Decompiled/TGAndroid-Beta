package defpackage;

import java.util.ArrayList;
public abstract class n1f {
    public static final void a(int i, int i2, ida idaVar) {
        idaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(idaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new tj7(idaVar.a(), arrayList);
    }
}
