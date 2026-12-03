package defpackage;

import java.util.ArrayList;
public final class jv3 {
    public final byte a;
    public final Object b;

    public jv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        wa waVar;
        byte b = this.a;
        int i2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((lv3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((jv3) obj2).a(i, z);
                }
                return;
            case 1:
                f25 f25Var = (f25) obj;
                f25Var.h++;
                int i4 = f25Var.j;
                if (!z) {
                    i2 = -1;
                }
                f25Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                ywc ywcVar = (ywc) obj;
                ppa ppaVar = ywcVar.w;
                if ((i == 1 || i == 3) && (waVar = ywcVar.a) != null) {
                    ywcVar.s = z;
                    waVar.removeCallbacks(ppaVar);
                    ppaVar.run();
                    return;
                }
                return;
        }
    }
}
