package defpackage;

import java.util.ArrayList;
public final class ew3 {
    public final byte a;
    public final Object b;

    public ew3(Object obj, byte b) {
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
                ArrayList arrayList = ((gw3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((ew3) obj2).a(i, z);
                }
                return;
            case 1:
                j45 j45Var = (j45) obj;
                j45Var.h++;
                int i4 = j45Var.j;
                if (!z) {
                    i2 = -1;
                }
                j45Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                z0d z0dVar = (z0d) obj;
                xta xtaVar = z0dVar.w;
                if ((i == 1 || i == 3) && (zaVar = z0dVar.a) != null) {
                    z0dVar.s = z;
                    zaVar.removeCallbacks(xtaVar);
                    xtaVar.run();
                    return;
                }
                return;
        }
    }
}
