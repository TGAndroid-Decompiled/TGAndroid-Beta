package defpackage;

import java.util.ArrayList;
public final class gw3 {
    public final byte a;
    public final Object b;

    public gw3(Object obj, byte b) {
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
                ArrayList arrayList = ((iw3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((gw3) obj2).a(i, z);
                }
                return;
            case 1:
                l45 l45Var = (l45) obj;
                l45Var.h++;
                int i4 = l45Var.j;
                if (!z) {
                    i2 = -1;
                }
                l45Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                i1d i1dVar = (i1d) obj;
                aua auaVar = i1dVar.w;
                if ((i == 1 || i == 3) && (zaVar = i1dVar.a) != null) {
                    i1dVar.s = z;
                    zaVar.removeCallbacks(auaVar);
                    auaVar.run();
                    return;
                }
                return;
        }
    }
}
