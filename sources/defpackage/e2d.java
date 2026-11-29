package defpackage;

import java.util.ArrayList;
public abstract class e2d extends Thread {
    public final y1d a;

    public e2d(String str, y1d y1dVar, int i) {
        super(str);
        this.a = y1dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        bj4 bj4Var = this.a.d;
        int i = 0;
        if (bj4Var != null) {
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.getClass();
                    } catch (Throwable unused) {
                        l55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (bj4Var != null) {
            ArrayList arrayList2 = (ArrayList) bj4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                l55 l55Var2 = (l55) obj2;
                try {
                    try {
                        l55Var2.getClass();
                    } catch (Throwable unused3) {
                        l55Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
