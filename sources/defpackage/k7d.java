package defpackage;

import java.util.ArrayList;
public abstract class k7d extends Thread {
    public final e7d a;

    public k7d(String str, e7d e7dVar, int i) {
        super(str);
        this.a = e7dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        dl4 dl4Var = this.a.d;
        int i = 0;
        if (dl4Var != null) {
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.getClass();
                    } catch (Throwable unused) {
                        a85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (dl4Var != null) {
            ArrayList arrayList2 = (ArrayList) dl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                a85 a85Var2 = (a85) obj2;
                try {
                    try {
                        a85Var2.getClass();
                    } catch (Throwable unused3) {
                        a85Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
