package defpackage;

import java.util.ArrayList;
public final class ut3 {
    public final byte a;
    public final Object b;

    public ut3(Object obj, byte b) {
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
                ArrayList arrayList = ((wt3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((ut3) obj2).a(i, z);
                }
                return;
            case 1:
                n05 n05Var = (n05) obj;
                n05Var.h++;
                int i4 = n05Var.j;
                if (!z) {
                    i2 = -1;
                }
                n05Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                zuc zucVar = (zuc) obj;
                mqa mqaVar = zucVar.w;
                if ((i == 1 || i == 3) && (waVar = zucVar.a) != null) {
                    zucVar.s = z;
                    waVar.removeCallbacks(mqaVar);
                    mqaVar.run();
                    return;
                }
                return;
        }
    }
}
