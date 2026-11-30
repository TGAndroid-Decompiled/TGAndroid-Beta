package defpackage;

import java.util.ArrayList;
public abstract class u1d extends Thread {
    public final o1d a;

    public u1d(String str, o1d o1dVar, int i) {
        super(str);
        this.a = o1dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        si4 si4Var = this.a.d;
        int i = 0;
        if (si4Var != null) {
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                        p45Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (si4Var != null) {
            ArrayList arrayList2 = (ArrayList) si4Var.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                p45 p45Var2 = (p45) obj2;
                try {
                    try {
                        p45Var2.getClass();
                    } catch (Throwable unused3) {
                        p45Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
