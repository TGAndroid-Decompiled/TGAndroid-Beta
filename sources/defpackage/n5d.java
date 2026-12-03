package defpackage;

import java.util.ArrayList;
public abstract class n5d extends Thread {
    public final h5d a;

    public n5d(String str, h5d h5dVar, int i) {
        super(str);
        this.a = h5dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        pk4 pk4Var = this.a.d;
        int i = 0;
        if (pk4Var != null) {
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.getClass();
                    } catch (Throwable unused) {
                        k75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (pk4Var != null) {
            ArrayList arrayList2 = (ArrayList) pk4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                k75 k75Var2 = (k75) obj2;
                try {
                    try {
                        k75Var2.getClass();
                    } catch (Throwable unused3) {
                        k75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
