package defpackage;

import java.util.ArrayList;
public final class dv6 implements Runnable {
    public final byte a;
    public final ew6 b;
    public final ArrayList c;
    public final String d;

    public dv6(ew6 ew6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = ew6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        ew6 ew6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new dv6(ew6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                ew6Var.b(str, arrayList);
                return;
            default:
                ew6Var.b(str, arrayList);
                return;
        }
    }
}
