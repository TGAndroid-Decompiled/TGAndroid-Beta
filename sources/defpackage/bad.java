package defpackage;

import java.util.ArrayList;
public abstract class bad extends Thread {
    public final v9d a;

    public bad(String str, v9d v9dVar, int i) {
        super(str);
        this.a = v9dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        wl4 wl4Var = this.a.d;
        int i = 0;
        if (wl4Var != null) {
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        y95Var.getClass();
                    } catch (Throwable unused) {
                        y95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (wl4Var != null) {
            ArrayList arrayList2 = (ArrayList) wl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                y95 y95Var2 = (y95) obj2;
                try {
                    try {
                        y95Var2.getClass();
                    } catch (Throwable unused3) {
                        y95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
