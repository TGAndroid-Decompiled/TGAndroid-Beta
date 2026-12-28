package defpackage;

import java.util.ArrayList;
public abstract class pwf extends Thread {
    public final jwf a;

    public pwf(String str, jwf jwfVar, int i) {
        super(str);
        this.a = jwfVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        sm4 sm4Var = this.a.d;
        int i = 0;
        if (sm4Var != null) {
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                        mb5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (sm4Var != null) {
            ArrayList arrayList2 = (ArrayList) sm4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                mb5 mb5Var2 = (mb5) obj2;
                try {
                    try {
                        mb5Var2.getClass();
                    } catch (Throwable unused3) {
                        mb5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
