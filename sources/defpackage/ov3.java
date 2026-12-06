package defpackage;

import java.util.ArrayList;
public final class ov3 {
    public final byte a;
    public final Object b;

    public ov3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        ya yaVar;
        byte b = this.a;
        int i2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((qv3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((ov3) obj2).a(i, z);
                }
                return;
            case 1:
                t25 t25Var = (t25) obj;
                t25Var.h++;
                int i4 = t25Var.j;
                if (!z) {
                    i2 = -1;
                }
                t25Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                wyc wycVar = (wyc) obj;
                jra jraVar = wycVar.w;
                if ((i == 1 || i == 3) && (yaVar = wycVar.a) != null) {
                    wycVar.s = z;
                    yaVar.removeCallbacks(jraVar);
                    jraVar.run();
                    return;
                }
                return;
        }
    }
}
