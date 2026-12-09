package defpackage;

import java.util.ArrayList;
public final class sv3 {
    public final byte a;
    public final Object b;

    public sv3(Object obj, byte b) {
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
                ArrayList arrayList = ((uv3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((sv3) obj2).a(i, z);
                }
                return;
            case 1:
                y35 y35Var = (y35) obj;
                y35Var.h++;
                int i4 = y35Var.j;
                if (!z) {
                    i2 = -1;
                }
                y35Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                ozc ozcVar = (ozc) obj;
                fsa fsaVar = ozcVar.w;
                if ((i == 1 || i == 3) && (zaVar = ozcVar.a) != null) {
                    ozcVar.s = z;
                    zaVar.removeCallbacks(fsaVar);
                    fsaVar.run();
                    return;
                }
                return;
        }
    }
}
