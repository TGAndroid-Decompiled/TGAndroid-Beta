package defpackage;

import java.util.ArrayList;
public final class j47 implements Runnable {
    public final byte a;
    public final n57 b;
    public final ArrayList c;
    public final String d;

    public j47(n57 n57Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = n57Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        n57 n57Var = this.b;
        switch (b) {
            case 0:
                an.h3(new j47(n57Var, arrayList, str, (byte) 2));
                return;
            case 1:
                n57Var.c(str, arrayList);
                return;
            default:
                n57Var.c(str, arrayList);
                return;
        }
    }
}
