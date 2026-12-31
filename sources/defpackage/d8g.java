package defpackage;

import java.util.ArrayList;
public abstract class d8g extends Thread {
    public final x7g a;

    public d8g(String str, x7g x7gVar, int i) {
        super(str);
        this.a = x7gVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        gk4 gk4Var = this.a.d;
        int i = 0;
        if (gk4Var != null) {
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.getClass();
                    } catch (Throwable unused) {
                        u85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (gk4Var != null) {
            ArrayList arrayList2 = (ArrayList) gk4Var.v();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                u85 u85Var2 = (u85) obj2;
                try {
                    try {
                        u85Var2.getClass();
                    } catch (Throwable unused3) {
                        u85Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
