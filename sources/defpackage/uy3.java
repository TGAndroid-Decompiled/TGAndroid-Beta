package defpackage;

import java.util.ArrayList;
public final class uy3 {
    public final byte a;
    public final Object b;

    public uy3(Object obj, byte b) {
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
                ArrayList arrayList = ((wy3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((uy3) obj2).a(i, z);
                }
                return;
            case 1:
                b95 b95Var = (b95) obj;
                b95Var.h++;
                int i4 = b95Var.j;
                if (!z) {
                    i2 = -1;
                }
                b95Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                vbd vbdVar = (vbd) obj;
                x1b x1bVar = vbdVar.w;
                if ((i == 1 || i == 3) && (zaVar = vbdVar.a) != null) {
                    vbdVar.s = z;
                    zaVar.removeCallbacks(x1bVar);
                    x1bVar.run();
                    return;
                }
                return;
        }
    }
}
