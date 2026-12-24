package defpackage;

import java.util.ArrayList;
public final class iw3 {
    public final byte a;
    public final Object b;

    public iw3(Object obj, byte b) {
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
                ArrayList arrayList = ((kw3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((iw3) obj2).a(i, z);
                }
                return;
            case 1:
                x45 x45Var = (x45) obj;
                x45Var.h++;
                int i4 = x45Var.j;
                if (!z) {
                    i2 = -1;
                }
                x45Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                s4d s4dVar = (s4d) obj;
                uva uvaVar = s4dVar.w;
                if ((i == 1 || i == 3) && (zaVar = s4dVar.a) != null) {
                    s4dVar.s = z;
                    zaVar.removeCallbacks(uvaVar);
                    uvaVar.run();
                    return;
                }
                return;
        }
    }
}
