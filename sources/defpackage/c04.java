package defpackage;

import java.util.ArrayList;
public final class c04 {
    public final byte a;
    public final Object b;

    public c04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        int i2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((e04) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((c04) obj2).a(i, z);
                }
                return;
            case 1:
                ka5 ka5Var = (ka5) obj;
                ka5Var.h++;
                int i4 = ka5Var.j;
                if (!z) {
                    i2 = -1;
                }
                ka5Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                ied iedVar = (ied) obj;
                l3b l3bVar = iedVar.w;
                if ((i == 1 || i == 3) && (zaVar = iedVar.a) != null) {
                    iedVar.s = z;
                    zaVar.removeCallbacks(l3bVar);
                    l3bVar.run();
                    return;
                }
                return;
        }
    }
}
