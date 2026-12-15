package defpackage;

import java.util.ArrayList;
public final class hw3 {
    public final byte a;
    public final Object b;

    public hw3(Object obj, byte b) {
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
                ArrayList arrayList = ((jw3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((hw3) obj2).a(i, z);
                }
                return;
            case 1:
                o45 o45Var = (o45) obj;
                o45Var.h++;
                int i4 = o45Var.j;
                if (!z) {
                    i2 = -1;
                }
                o45Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                m1d m1dVar = (m1d) obj;
                dua duaVar = m1dVar.w;
                if ((i == 1 || i == 3) && (zaVar = m1dVar.a) != null) {
                    m1dVar.s = z;
                    zaVar.removeCallbacks(duaVar);
                    duaVar.run();
                    return;
                }
                return;
        }
    }
}
