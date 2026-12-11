package defpackage;

import java.util.ArrayList;
public abstract class v7d extends Thread {
    public final p7d a;

    public v7d(String str, p7d p7dVar, int i) {
        super(str);
        this.a = p7dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        hl4 hl4Var = this.a.d;
        int i = 0;
        if (hl4Var != null) {
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.getClass();
                    } catch (Throwable unused) {
                        e95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (hl4Var != null) {
            ArrayList arrayList2 = (ArrayList) hl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                e95 e95Var2 = (e95) obj2;
                try {
                    try {
                        e95Var2.getClass();
                    } catch (Throwable unused3) {
                        e95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
