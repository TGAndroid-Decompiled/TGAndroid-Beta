package defpackage;

import java.util.ArrayList;
public final class gv3 {
    public final byte a;
    public final Object b;

    public gv3(Object obj, byte b) {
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
                ArrayList arrayList = ((iv3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((gv3) obj2).a(i, z);
                }
                return;
            case 1:
                j35 j35Var = (j35) obj;
                j35Var.h++;
                int i4 = j35Var.j;
                if (!z) {
                    i2 = -1;
                }
                j35Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                wzf wzfVar = (wzf) obj;
                o6a o6aVar = wzfVar.w;
                if ((i == 1 || i == 3) && (zaVar = wzfVar.a) != null) {
                    wzfVar.s = z;
                    zaVar.removeCallbacks(o6aVar);
                    o6aVar.run();
                    return;
                }
                return;
        }
    }
}
