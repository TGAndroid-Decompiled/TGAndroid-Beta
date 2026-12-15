package defpackage;

import java.util.ArrayList;
public abstract class dad extends Thread {
    public final x9d a;

    public dad(String str, x9d x9dVar, int i) {
        super(str);
        this.a = x9dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        wl4 wl4Var = this.a.d;
        int i = 0;
        if (wl4Var != null) {
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.getClass();
                    } catch (Throwable unused) {
                        aa5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (wl4Var != null) {
            ArrayList arrayList2 = (ArrayList) wl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                aa5 aa5Var2 = (aa5) obj2;
                try {
                    try {
                        aa5Var2.getClass();
                    } catch (Throwable unused3) {
                        aa5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
