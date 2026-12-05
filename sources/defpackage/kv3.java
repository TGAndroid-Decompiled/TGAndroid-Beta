package defpackage;

import java.util.ArrayList;
public final class kv3 {
    public final byte a;
    public final Object b;

    public kv3(Object obj, byte b) {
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
                ArrayList arrayList = ((mv3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((kv3) obj2).a(i, z);
                }
                return;
            case 1:
                n25 n25Var = (n25) obj;
                n25Var.h++;
                int i4 = n25Var.j;
                if (!z) {
                    i2 = -1;
                }
                n25Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                pyc pycVar = (pyc) obj;
                wqa wqaVar = pycVar.w;
                if ((i == 1 || i == 3) && (waVar = pycVar.a) != null) {
                    pycVar.s = z;
                    waVar.removeCallbacks(wqaVar);
                    wqaVar.run();
                    return;
                }
                return;
        }
    }
}
