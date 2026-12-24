package defpackage;

import java.util.ArrayList;
public abstract class idd extends Thread {
    public final cdd a;

    public idd(String str, cdd cddVar, int i) {
        super(str);
        this.a = cddVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        sl4 sl4Var = this.a.d;
        int i = 0;
        if (sl4Var != null) {
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                        ha5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (sl4Var != null) {
            ArrayList arrayList2 = (ArrayList) sl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ha5 ha5Var2 = (ha5) obj2;
                try {
                    try {
                        ha5Var2.getClass();
                    } catch (Throwable unused3) {
                        ha5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
