package defpackage;

import java.util.ArrayList;
public final class qt3 {
    public final byte a;
    public final Object b;

    public qt3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        va vaVar;
        byte b = this.a;
        int i2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((st3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((qt3) obj2).a(i, z);
                }
                return;
            case 1:
                sz4 sz4Var = (sz4) obj;
                sz4Var.h++;
                int i4 = sz4Var.j;
                if (!z) {
                    i2 = -1;
                }
                sz4Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                otc otcVar = (otc) obj;
                pxa pxaVar = otcVar.w;
                if ((i == 1 || i == 3) && (vaVar = otcVar.a) != null) {
                    otcVar.s = z;
                    vaVar.removeCallbacks(pxaVar);
                    pxaVar.run();
                    return;
                }
                return;
        }
    }
}
