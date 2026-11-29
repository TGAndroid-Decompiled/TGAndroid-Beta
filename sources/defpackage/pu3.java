package defpackage;

import java.util.ArrayList;
public final class pu3 {
    public final byte a;
    public final Object b;

    public pu3(Object obj, byte b) {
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
                ArrayList arrayList = ((ru3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((pu3) obj2).a(i, z);
                }
                return;
            case 1:
                o05 o05Var = (o05) obj;
                o05Var.h++;
                int i4 = o05Var.j;
                if (!z) {
                    i2 = -1;
                }
                o05Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                ytc ytcVar = (ytc) obj;
                mpa mpaVar = ytcVar.w;
                if ((i == 1 || i == 3) && (waVar = ytcVar.a) != null) {
                    ytcVar.s = z;
                    waVar.removeCallbacks(mpaVar);
                    mpaVar.run();
                    return;
                }
                return;
        }
    }
}
