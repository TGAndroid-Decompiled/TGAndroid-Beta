package defpackage;

import java.util.ArrayList;
public abstract class q9d extends Thread {
    public final k9d a;

    public q9d(String str, k9d k9dVar, int i) {
        super(str);
        this.a = k9dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        tl4 tl4Var = this.a.d;
        int i = 0;
        if (tl4Var != null) {
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                        v95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (tl4Var != null) {
            ArrayList arrayList2 = (ArrayList) tl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                v95 v95Var2 = (v95) obj2;
                try {
                    try {
                        v95Var2.getClass();
                    } catch (Throwable unused3) {
                        v95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
