package defpackage;

import java.util.ArrayList;
public abstract class e8d extends Thread {
    public final y7d a;

    public e8d(String str, y7d y7dVar, int i) {
        super(str);
        this.a = y7dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        hl4 hl4Var = this.a.d;
        int i = 0;
        if (hl4Var != null) {
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.getClass();
                    } catch (Throwable unused) {
                        f95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (hl4Var != null) {
            ArrayList arrayList2 = (ArrayList) hl4Var.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                f95 f95Var2 = (f95) obj2;
                try {
                    try {
                        f95Var2.getClass();
                    } catch (Throwable unused3) {
                        f95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
