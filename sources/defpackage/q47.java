package defpackage;

import java.util.ArrayList;
public final class q47 implements Runnable {
    public final byte a;
    public final u57 b;
    public final ArrayList c;
    public final String d;

    public q47(u57 u57Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = u57Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        u57 u57Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new q47(u57Var, arrayList, str, (byte) 2));
                return;
            case 1:
                u57Var.c(str, arrayList);
                return;
            default:
                u57Var.c(str, arrayList);
                return;
        }
    }
}
