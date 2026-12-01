package defpackage;

import java.util.ArrayList;
public final class ou3 {
    public final byte a;
    public final Object b;

    public ou3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        va vaVar;
        byte b = this.a;
        int i2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((qu3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((ou3) obj2).a(i, z);
                }
                return;
            case 1:
                j15 j15Var = (j15) obj;
                j15Var.h++;
                int i4 = j15Var.j;
                if (!z) {
                    i2 = -1;
                }
                j15Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                dwc dwcVar = (dwc) obj;
                apa apaVar = dwcVar.w;
                if ((i == 1 || i == 3) && (vaVar = dwcVar.a) != null) {
                    dwcVar.s = z;
                    vaVar.removeCallbacks(apaVar);
                    apaVar.run();
                    return;
                }
                return;
        }
    }
}
