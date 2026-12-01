package defpackage;

import java.util.ArrayList;
public abstract class l4d extends Thread {
    public final f4d a;

    public l4d(String str, f4d f4dVar, int i) {
        super(str);
        this.a = f4dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        wj4 wj4Var = this.a.d;
        int i = 0;
        if (wj4Var != null) {
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                        q65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (wj4Var != null) {
            ArrayList arrayList2 = (ArrayList) wj4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                q65 q65Var2 = (q65) obj2;
                try {
                    try {
                        q65Var2.getClass();
                    } catch (Throwable unused3) {
                        q65Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
