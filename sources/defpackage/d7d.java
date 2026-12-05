package defpackage;

import java.util.ArrayList;
public abstract class d7d extends Thread {
    public final x6d a;

    public d7d(String str, x6d x6dVar, int i) {
        super(str);
        this.a = x6dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        bl4 bl4Var = this.a.d;
        int i = 0;
        if (bl4Var != null) {
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.getClass();
                    } catch (Throwable unused) {
                        u75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (bl4Var != null) {
            ArrayList arrayList2 = (ArrayList) bl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                u75 u75Var2 = (u75) obj2;
                try {
                    try {
                        u75Var2.getClass();
                    } catch (Throwable unused3) {
                        u75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
