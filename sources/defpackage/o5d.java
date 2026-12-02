package defpackage;

import java.util.ArrayList;
public abstract class o5d extends Thread {
    public final i5d a;

    public o5d(String str, i5d i5dVar, int i) {
        super(str);
        this.a = i5dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        qk4 qk4Var = this.a.d;
        int i = 0;
        if (qk4Var != null) {
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                l75 l75Var = (l75) obj;
                try {
                    try {
                        l75Var.getClass();
                    } catch (Throwable unused) {
                        l75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (qk4Var != null) {
            ArrayList arrayList2 = (ArrayList) qk4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                l75 l75Var2 = (l75) obj2;
                try {
                    try {
                        l75Var2.getClass();
                    } catch (Throwable unused3) {
                        l75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
