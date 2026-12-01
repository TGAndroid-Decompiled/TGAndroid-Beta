package defpackage;

import java.util.ArrayList;
public abstract class o4d extends Thread {
    public final i4d a;

    public o4d(String str, i4d i4dVar, int i) {
        super(str);
        this.a = i4dVar;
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
                r65 r65Var = (r65) obj;
                try {
                    try {
                        r65Var.getClass();
                    } catch (Throwable unused) {
                        r65Var.getClass();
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
                r65 r65Var2 = (r65) obj2;
                try {
                    try {
                        r65Var2.getClass();
                    } catch (Throwable unused3) {
                        r65Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
