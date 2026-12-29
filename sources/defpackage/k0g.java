package defpackage;

import java.util.ArrayList;
public abstract class k0g extends Thread {
    public final e0g a;

    public k0g(String str, e0g e0gVar, int i) {
        super(str);
        this.a = e0gVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        tm4 tm4Var = this.a.d;
        int i = 0;
        if (tm4Var != null) {
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                        ob5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (tm4Var != null) {
            ArrayList arrayList2 = (ArrayList) tm4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ob5 ob5Var2 = (ob5) obj2;
                try {
                    try {
                        ob5Var2.getClass();
                    } catch (Throwable unused3) {
                        ob5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
