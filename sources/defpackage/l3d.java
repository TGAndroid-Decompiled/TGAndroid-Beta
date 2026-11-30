package defpackage;

import java.util.ArrayList;
public abstract class l3d extends Thread {
    public final f3d a;

    public l3d(String str, f3d f3dVar, int i) {
        super(str);
        this.a = f3dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        zi4 zi4Var = this.a.d;
        int i = 0;
        if (zi4Var != null) {
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.getClass();
                    } catch (Throwable unused) {
                        t55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (zi4Var != null) {
            ArrayList arrayList2 = (ArrayList) zi4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                t55 t55Var2 = (t55) obj2;
                try {
                    try {
                        t55Var2.getClass();
                    } catch (Throwable unused3) {
                        t55Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
