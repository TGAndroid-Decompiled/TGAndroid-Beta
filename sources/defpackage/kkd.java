package defpackage;

import java.util.ArrayList;
public abstract class kkd extends Thread {
    public final ekd a;

    public kkd(String str, ekd ekdVar, int i) {
        super(str);
        this.a = ekdVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        pp4 pp4Var = this.a.d;
        int i = 0;
        if (pp4Var != null) {
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.getClass();
                    } catch (Throwable unused) {
                        oe5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (pp4Var != null) {
            ArrayList arrayList2 = (ArrayList) pp4Var.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                oe5 oe5Var2 = (oe5) obj2;
                try {
                    try {
                        oe5Var2.getClass();
                    } catch (Throwable unused3) {
                        oe5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
